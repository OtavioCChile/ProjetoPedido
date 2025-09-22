package org.example;

import java.time.LocalDate;

public class Pedido {

    private int qtdEstoque;
    private int qtdComprada;
    private double precoUnitario;
    private boolean statusProduto;
    private boolean isEletronico;
    private boolean isInterior;

    public Pedido(int qtdEstoque, int qtdComprada, double precoUnitario, boolean statusProduto, boolean isEletronico, boolean isInterior) {
        this.qtdEstoque = qtdEstoque;
        this.qtdComprada = qtdComprada;
        this.precoUnitario = precoUnitario;
        this.statusProduto = statusProduto;
        this.isEletronico = isEletronico;
        this.isInterior = isInterior;
    }

    public int getQtdEstoque() {
        return qtdEstoque;
    }

    public void setQtdEstoque(int qtdEstoque) {
        this.qtdEstoque = qtdEstoque;
    }

    public int getQtdComprada() {
        return qtdComprada;
    }

    public void setQtdComprada(int qtdComprada) {
        this.qtdComprada = qtdComprada;
    }

    public double getPrecoUnitario() {
        return precoUnitario;
    }

    public void setPrecoUnitario(double precoUnitario) {
        this.precoUnitario = precoUnitario;
    }

    public boolean isStatusProduto() {
        return statusProduto;
    }

    public void setStatusProduto(boolean statusProduto) {
        this.statusProduto = statusProduto;
    }

    public boolean isEletronico() {
        return isEletronico;
    }

    public void setEletronico(boolean eletronico) {
        isEletronico = eletronico;
    }

    public boolean isInterior() {
        return isInterior;
    }

    public void setInterior(boolean interior) {
        isInterior = interior;
    }
}
