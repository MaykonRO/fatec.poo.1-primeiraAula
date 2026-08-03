package org.yourcompany.myproject;


public class Contador {
    int quantidade;

    void incrementar(){
        quantidade++;
    }

    void decrementar(){
        if (quantidade > 0) quantidade--;
    }

    void zerar(){
        quantidade = 0;
    }

    void mostrar(){
        System.out.println("Quantidade: "+ quantidade);
    }

}
