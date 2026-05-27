package com.example.voltguard.model;

import com.example.voltguard.enums.PerfilUsuario;

public class Usuario {
    private int id;
    private String nome;
    private String cpf;
    private String email;
    private PerfilUsuario perfil;
    private boolean ativo;  
    

    public Usuario (int id, String nome, String cpf, String email, PerfilUsuario perfil){
       

        if (nome == null || nome.isBlank()){ 
           throw new IllegalArgumentException("Nome não pode ser vazio"); 
        } else {
            this.nome = nome;    
        }
        if (cpf == null || cpf.isBlank()){ // null verifica se o valor não é nulo e o .isBlak verifica se é vazio ou branco
            throw new IllegalArgumentException("CPF não pode ser vazio");
        }
        else if (! cpf.matches("\\d{11}")){ // o matches verifica se tem exatamente 11 digitos numericos o \d indica que serve apenas numeros e o {11} indica a quantidade
            throw new IllegalArgumentException("O CPF deve conter 11 digitos numéricos");
        }
        else {
           this.cpf = cpf; 
        }
        if (email == null || email.isBlank()){
            throw new IllegalArgumentException("Email não pode ser vazio");
        }
        else{
          this.email = email;  
        }
         if (perfil == null){
            throw new IllegalArgumentException("Perfil não pode ser vazio");
        }
        else{
          this.perfil = perfil;  
        }
        
        this.ativo = true;
    }

    public int getId(){ // não usa set no ID porque não pode modificar esse dado
        return id;
    }
   
   public String getNome(){
    return nome;
   }
   public void setNome (String nome){
     if (nome == null || nome.isBlank()){ 
           throw new IllegalArgumentException("Nome não pode ser vazio"); 
        } else {
            this.nome = nome;    
        }
   }
   public String getCpf(){ // não usa set no CPF porque não pode modificar esse dado
    return cpf;
   }
   public String getEmail(){
    return email;
   }
   public void setEmail(String email){
      if (email == null || email.isBlank()){
            throw new IllegalArgumentException("Email não pode ser vazio");
        }
        else{
          this.email = email;  
        }
   }
   public PerfilUsuario getPerfil(){
    return perfil;
   }
   public void setPerfil (PerfilUsuario perfil){
     if (perfil == null){
            throw new IllegalArgumentException("Perfil não pode ser vazio");
        }
        else{
          this.perfil = perfil;  
        }
   }
   public boolean isAtivo(){
    return ativo;
   }    
   public void ativar(){
    this.ativo = true;
   }
   public void inativar(){
    this.ativo = false;
   }
}
