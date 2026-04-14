package com.example.nivelamentobranagh;

import android.util.Log;

public class Fornecedor implements iCRUD{
    private String nome;

    private double cnpj;

    public String getNome() {
        return nome;
    }

    public Double getCnpj() {
        return cnpj;
    }

    public void setCnpj(double cnpj) {
        this.cnpj = cnpj;
    }

    public void setNome(String nome) {
        this.nome = nome;


    }   public void incluir() {
        Log.i(API.TAG, "incluir: Fornecedor ");
    }

    @Override
    public void alterar() {
        Log.i(API.TAG, "alterar: Fornecedor ");
    }

    @Override
    public void deletar() {
        Log.i(API.TAG, "deletar: Fornecedor ");
    }

    @Override
    public void listar() {
        Log.i(API.TAG, "listar: Fornecedor ");
    }

}
