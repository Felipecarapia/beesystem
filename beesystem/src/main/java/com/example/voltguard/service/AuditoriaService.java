package com.example.voltguard.service;

import com.example.voltguard.enums.TipoAcaoAuditoria;
import com.example.voltguard.model.RegistroAuditoria;
import com.example.voltguard.model.Usuario;
public class AuditoriaService {
    
    public void registrarAuditoria(Usuario usuario, TipoAcaoAuditoria acao){
        if (usuario == null){
             throw new IllegalArgumentException("Usuário vazio");
        }
        if ( acao == null){
            throw new IllegalArgumentException("Ação vazia");
        }
        // Futuramente o Repository salvará a auditoria no Supabase e vai retirar isso abaixo 
        RegistroAuditoria registrarAuditoria = new RegistroAuditoria(usuario, acao);
        
    }
    public void listarAuditorias(Usuario usuario, GerenteService gerenteService ){
       gerenteService.verificarGerente(usuario);
       // Futuramente o Repository buscará os logs no Supabase
    }
}
