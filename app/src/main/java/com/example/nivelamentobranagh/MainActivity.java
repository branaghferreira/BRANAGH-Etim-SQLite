package com.example.nivelamentobranagh;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    Fornecedor fornecedor;
    Produto produto;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);

        setContentView(R.layout.activity_main);

        fornecedor = new Fornecedor();
        fornecedor.setNome("Salon Line");
        fornecedor.setCnpj(25.6374837938);
        fornecedor.incluir();
        fornecedor.alterar();
        fornecedor.deletar();
        fornecedor.listar();


        produto = new Produto();
        produto.setNome("Creme de Cabelo");
        produto.setPreco(15.99);
        produto.incluir();
        produto.alterar();
        produto.deletar();
        produto.listar();


        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

}