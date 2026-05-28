package com.example.voltguard.service;

import java.time.LocalDate;
import java.time.YearMonth;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.voltguard.dto.AlertaValidadeDto;
import com.example.voltguard.dto.DashboardResponseDto;
import com.example.voltguard.dto.GiroEstoqueMaterialDto;
import com.example.voltguard.dto.GiroEstoquePeriodoDto;
import com.example.voltguard.dto.PerformanceFornecedorDto;
import com.example.voltguard.enums.PerfilUsuario;
import com.example.voltguard.enums.StatusPedido;
import com.example.voltguard.model.ItemPedido;
import com.example.voltguard.model.Material;
import com.example.voltguard.model.Pedido;
import com.example.voltguard.model.Usuario;

@Service
public class DashboardService {

    private static final int MESES_ANALISADOS = 6;
    private static final int DIAS_ALERTA_VALIDADE = 30;
    private static final DateTimeFormatter FORMATADOR_MES = DateTimeFormatter.ofPattern("yyyy-MM");

    private final PedidoService pedidoService;
    private final MaterialService materialService;

    public DashboardService(PedidoService pedidoService, MaterialService materialService) {
        this.pedidoService = pedidoService;
        this.materialService = materialService;
    }

    @Transactional(readOnly = true)
    public DashboardResponseDto montarDashboard(Usuario usuario) {
        verificarAcesso(usuario);

        List<Pedido> pedidos = usuario.getPerfil() == PerfilUsuario.GERENTE
                ? pedidoService.listarTodos()
                : pedidoService.listarPorVendedor(usuario.getId());

        List<Pedido> pedidosAprovados = pedidos.stream()
                .filter(pedido -> pedido.getStatus() == StatusPedido.APROVADO)
                .toList();

        List<ItemPedido> itensAprovados = pedidosAprovados.stream()
                .flatMap(pedido -> pedido.getItens().stream())
                .toList();

        List<GiroEstoquePeriodoDto> giroEstoqueMensal = montarGiroMensal(pedidosAprovados);
        List<GiroEstoqueMaterialDto> giroEstoquePorMaterial = montarGiroPorMaterial(itensAprovados);
        List<AlertaValidadeDto> alertasValidade = usuario.getPerfil() == PerfilUsuario.GERENTE
                ? montarAlertasValidade()
                : List.of();
        List<PerformanceFornecedorDto> performanceFornecedores = usuario.getPerfil() == PerfilUsuario.GERENTE
                ? montarPerformanceFornecedores(itensAprovados)
                : List.of();

        return new DashboardResponseDto(
                usuario.getPerfil(),
                usuario.getPerfil() == PerfilUsuario.GERENTE,
                pedidosAprovados.size(),
                itensAprovados.stream().mapToLong(ItemPedido::getQuantidade).sum(),
                giroEstoqueMensal,
                giroEstoquePorMaterial,
                alertasValidade,
                performanceFornecedores);
    }

    private void verificarAcesso(Usuario usuario) {
        if (usuario == null) {
            throw new IllegalArgumentException("Usuário vazio");
        }
        if (usuario.getPerfil() != PerfilUsuario.GERENTE && usuario.getPerfil() != PerfilUsuario.VENDEDOR) {
            throw new IllegalArgumentException("Acesso negado. Apenas gerente ou vendedor podem acessar o dashboard");
        }
    }

    private List<GiroEstoquePeriodoDto> montarGiroMensal(List<Pedido> pedidosAprovados) {
        Map<YearMonth, long[]> acumuladoPorMes = new LinkedHashMap<>();
        YearMonth mesAtual = YearMonth.now();

        for (int indice = MESES_ANALISADOS - 1; indice >= 0; indice--) {
            acumuladoPorMes.put(mesAtual.minusMonths(indice), new long[] {0L, 0L});
        }

        for (Pedido pedido : pedidosAprovados) {
            YearMonth mesPedido = YearMonth.from(pedido.getDataCriacao());
            long[] acumulado = acumuladoPorMes.get(mesPedido);
            if (acumulado != null) {
                acumulado[0] += pedido.getItens().stream().mapToLong(ItemPedido::getQuantidade).sum();
                acumulado[1] += 1;
            }
        }

        return acumuladoPorMes.entrySet().stream()
                .map(entrada -> new GiroEstoquePeriodoDto(
                        entrada.getKey().format(FORMATADOR_MES),
                        entrada.getValue()[0],
                        entrada.getValue()[1]))
                .toList();
    }

    private List<GiroEstoqueMaterialDto> montarGiroPorMaterial(List<ItemPedido> itensAprovados) {
        Map<Integer, AcumuladoMaterial> acumuladoPorMaterial = new LinkedHashMap<>();

        for (ItemPedido item : itensAprovados) {
            Material material = item.getMaterial();
            acumuladoPorMaterial.compute(material.getId(), (id, acumulado) -> {
                if (acumulado == null) {
                    acumulado = new AcumuladoMaterial(material);
                }
                acumulado.quantidadeItens += item.getQuantidade();
                return acumulado;
            });
        }

        return acumuladoPorMaterial.values().stream()
                .sorted(Comparator.comparingLong(AcumuladoMaterial::quantidadeItens).reversed())
                .limit(5)
                .map(acumulado -> new GiroEstoqueMaterialDto(
                        acumulado.material().getId(),
                        acumulado.material().getNome(),
                        normalizarFornecedor(acumulado.material().getFornecedor()),
                        acumulado.quantidadeItens()))
                .toList();
    }

    private List<AlertaValidadeDto> montarAlertasValidade() {
        LocalDate limiteAlerta = LocalDate.now().plusDays(DIAS_ALERTA_VALIDADE);
        return materialService.listarTodos().stream()
                .filter(material -> material.estaVencido() || !material.getDataValidade().isAfter(limiteAlerta))
                .sorted(Comparator.comparing(Material::getDataValidade))
                .map(material -> new AlertaValidadeDto(
                        material.getId(),
                        material.getNome(),
                        normalizarFornecedor(material.getFornecedor()),
                        material.getDataValidade(),
                        java.time.temporal.ChronoUnit.DAYS.between(LocalDate.now(), material.getDataValidade()),
                        material.estaVencido() ? "VENCIDO" : "EXPIRANDO"))
                .toList();
    }

    private List<PerformanceFornecedorDto> montarPerformanceFornecedores(List<ItemPedido> itensAprovados) {
        Map<String, AcumuladoFornecedor> acumuladoPorFornecedor = new LinkedHashMap<>();

        for (ItemPedido item : itensAprovados) {
            Material material = item.getMaterial();
            String fornecedor = normalizarFornecedor(material.getFornecedor());
            acumuladoPorFornecedor.compute(fornecedor, (nome, acumulado) -> {
                if (acumulado == null) {
                    acumulado = new AcumuladoFornecedor();
                }
                acumulado.quantidadeItens += item.getQuantidade();
                acumulado.materiais.add(material.getId());
                return acumulado;
            });
        }

        return acumuladoPorFornecedor.entrySet().stream()
                .map(entrada -> new PerformanceFornecedorDto(
                        entrada.getKey(),
                        entrada.getValue().quantidadeItens,
                        entrada.getValue().materiais.size()))
                .sorted(Comparator.comparingLong(PerformanceFornecedorDto::quantidadeItens).reversed())
                .toList();
    }

    private String normalizarFornecedor(String fornecedor) {
        if (fornecedor == null || fornecedor.isBlank()) {
            return "Nao informado";
        }
        return fornecedor.trim();
    }

    private static final class AcumuladoMaterial {

        private final Material material;
        private long quantidadeItens;

        private AcumuladoMaterial(Material material) {
            this.material = Objects.requireNonNull(material);
        }

        private Material material() {
            return material;
        }

        private long quantidadeItens() {
            return quantidadeItens;
        }
    }

    private static final class AcumuladoFornecedor {

        private long quantidadeItens;
        private final List<Integer> materiais = new ArrayList<>();
    }
}
