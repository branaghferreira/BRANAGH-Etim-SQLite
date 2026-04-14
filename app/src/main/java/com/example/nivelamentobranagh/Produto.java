package com.example.nivelamentobranagh;

import android.util.Log;

public class Produto implements iCRUD{
    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        this.preco = preco;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    private double preco;
    private String nome;




    @Override
    public void incluir() {
        Log.i(API.TAG, "incluir: Produto ");
    }

    @Override
    public void alterar() {
        Log.i(API.TAG, "alterar: Produto ");
    }

    @Override
    public void deletar() {
        Log.i(API.TAG, "deletar: Produto ");
    }

    @Override
    public void listar() {
        Log.i(API.TAG, "listar: Produto ");
    }
}
