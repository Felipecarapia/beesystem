package com.example.voltguard.model;

import java.time.LocalDate;

public class Material {
    private int id;
    private String nome;
    private LocalDate dataValidade;

    public Material (String nome, LocalDate dataValidade){

        // o ID é gerado no supabase 

        if (nome == null || nome.isBlank()){
            throw new IllegalArgumentException("O nome não pode ser vazio");
        }
        else {
            this.nome=nome;
        }
        if(dataValidade == null){
             throw new IllegalArgumentException("Insira a validade do produto ");
             
        }
            else if (dataValidade.isBefore(LocalDate.now())){
                throw new IllegalArgumentException("Produto vencido");
            }
                else {
                    this.dataValidade = dataValidade;
                }
    }

    public String getNome(){
        return nome;
    }
    public LocalDate getDataValiDate(){
        return dataValidade;
    }

    public boolean estaVencido (){
        if(dataValidade.isBefore(LocalDate.now())){
            return true;
        }
        else {
            return false;
        }   
    }
}
