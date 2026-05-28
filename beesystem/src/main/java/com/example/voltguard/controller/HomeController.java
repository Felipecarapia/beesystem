package com.example.voltguard.controller;

import com.example.voltguard.dto.DashboardResponseDto;
import com.example.voltguard.model.Usuario;
import com.example.voltguard.service.DashboardService;
import com.example.voltguard.service.UsuarioService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/home")
public class HomeController {

    private final DashboardService dashboardService;
    private final UsuarioService usuarioService;

    public HomeController(DashboardService dashboardService, UsuarioService usuarioService) {
        this.dashboardService = dashboardService;
        this.usuarioService = usuarioService;
    }

    @GetMapping("/{usuarioId}")
    public ResponseEntity<DashboardResponseDto> dashboard(@PathVariable("usuarioId") Integer usuarioId) {
        Usuario usuario = usuarioService.buscarPorId(usuarioId);
        return ResponseEntity.ok(dashboardService.montarDashboard(usuario));
    }
}
