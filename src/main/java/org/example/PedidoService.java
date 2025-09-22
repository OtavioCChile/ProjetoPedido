package org.example;

import java.time.LocalDate;

public class PedidoService {

    private static final double PERC_DESCONTO = 0.1; // %
    private static final double TETO_DESCONTO = 50; // R$

    private static final LocalDate DATA_EXP = LocalDate.parse("2025-11-11");

    private static final double ICMS = 0.18; // % só para eletronicos
    private static final double PERC_CASHBACK = 0.01;

    private static final int GASTO_FRETE_GRATIS = 200; // MAIOR QUE 200 REAIS
    private static final int FRETE_PADRAO = 20;
    private static final int FRETE_INTERIOR = 30;


    private void validarAtributos(Pedido pedido){
       if (pedido.getPrecoUnitario() < 0) throw new
               IllegalArgumentException("O valor unitário não pode ser negativo, pedido cancelado");
       if (pedido.getQtdComprada() <= 0) throw new
               IllegalArgumentException("A quantidade comprada não pode ser zero ou negativa, pedido cancelado");
       if(!pedido.isStatusProduto()) throw new
               IllegalArgumentException("Produto Inativo, pedido cancelado");
       if (pedido.getQtdEstoque() < 0) throw new
               IllegalArgumentException("FURO DE ESTOQUE, pedido cancelado");
       if (pedido.getQtdEstoque()<pedido.getQtdComprada()) throw new
               IllegalArgumentException("Estoque insuficiente, pedido cancelado");
    }

    private void validarSubTotal(double total){
        if (total<10.0) throw new
                IllegalArgumentException("Valor insuficiente, pedido cancelado");
    }

    public double CalculaPreco(Pedido pedido){
        double total=0.0;
        double descontoCupom=0.0;
        double cashback=0.0;
        boolean cupomValido=false;
        validarAtributos(pedido);

        // calculando o valor final
        total = pedido.getPrecoUnitario() * pedido.getQtdComprada();
        validarSubTotal(total); // validando o subtotal, se calcular no final, ele sempre será maior que R$10,00.

        // calculando o desconto cupom
        if (DATA_EXP != null && DATA_EXP.isAfter(LocalDate.now())) {
            descontoCupom = total * PERC_DESCONTO;
            cupomValido = true;
        }
        if (descontoCupom>TETO_DESCONTO) descontoCupom = TETO_DESCONTO;
        total=total-descontoCupom;
        // System.out.println("Desconto Cupom: "+descontoCupom);

        //calculando o cashback
        if(!cupomValido){
            cashback = total*PERC_CASHBACK;
        }
        //System.out.println("cbck: " + cashback + '\n');
        //System.out.println("subtotal: " + total + '\n');


        // calculando o ICMS
        if (pedido.isEletronico()){
            total = total + (total * ICMS);
        }

        total = CalculaFrete(pedido, total);

        return total;
    }

    private static double CalculaFrete(Pedido pedido, double total) {
        double frete;

        if(total>=GASTO_FRETE_GRATIS){
            frete=0;
        } else{
            if(pedido.isInterior()){
                frete=FRETE_INTERIOR;
            }else{
                frete=FRETE_PADRAO;
            }
        }
        total = total + frete;
        return total;
    }


    public static void main(String[] args){
        Pedido p1 = new Pedido(100, 10, 20.0, true, false, false);
        Pedido p2 = new Pedido(100, 90, 10.0, true, true, true);
        PedidoService ps = new PedidoService();
        System.out.println("Valor final do pedido 1: " + ps.CalculaPreco(p1));
        System.out.println("Valor final do pedido 2: " + ps.CalculaPreco(p2));
    }

}
