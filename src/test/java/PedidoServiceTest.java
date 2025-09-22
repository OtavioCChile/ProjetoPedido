import org.example.Pedido;
import org.example.PedidoService;
import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class PedidoServiceTest {

    private final PedidoService ps = new PedidoService();
    private static final double DELTA = 0.001;

    //validar não permite produto inativo
    @Test(expected = IllegalArgumentException.class)
    public void validarInativo(){
        ps.CalculaPreco(new Pedido(10,9,10,false,true,true));
    }

    // validar estoque insuficiente
    @Test(expected = IllegalArgumentException.class)
    public void validarEstoque(){
        ps.CalculaPreco(new Pedido(10,11,10,true,true,true));
    }

    // total final deve ser >=10 | Se calcular pelo total final, o valor sempre será maior que 10 por conta do frete,
    // assim, calculei pelo subtotal (precoUnitario*qtdComprada)
    @Test (expected = IllegalArgumentException.class)
    public void validarPrecoMinimo(){
        ps.CalculaPreco(new Pedido(10,1,4.0,true,false,false));
    }

    @Test
    public void deveAplicarCupomComDesconto(){
        Pedido pedido = new Pedido(100, 10, 20.0, true, false, false);
        double total = ps.CalculaPreco(pedido);
        // subtotal = 200, cupom 10% = 20, desconto aplicado = 20
        assertEquals(180, total-20, DELTA);
    }

    @Test
    public void deveAplicarCupomComDescontoLimitadoAoTeto(){
        Pedido pedido = new Pedido(100, 90, 10.0, true, false, false);
        double total = ps.CalculaPreco(pedido);
        assertEquals(850, total, DELTA);
    }

    @Test
    public void deveAplicarICMSEletronico() {
        Pedido pedido = new Pedido(50, 5, 50.0, true, true, false);
        double total = ps.CalculaPreco(pedido);
        // subtotal = 250 -> cupom = 25 -> total = 225 -> + 18% ICMS | FRETE GRATIS!
        assertEquals(265.5, total, DELTA);
    }

    @Test
    public void deveAplicarFreteGratis() {
        Pedido pedido = new Pedido(20, 10, 25.0, true, false, false);
        double total = ps.CalculaPreco(pedido);
        // subtotal = 250 -> desconto 25 -> total = 225 -> frete grátis
        assertEquals(225, total, DELTA);
    }

    @Test
    public void deveAplicarFretePadrao() {
        Pedido pedido = new Pedido(20, 5, 20.0, true, false, false);
        double total = ps.CalculaPreco(pedido);
        // subtotal = 100 -> desconto 10 -> total = 90 -> +20 frete = 110
        assertEquals(110, total, DELTA);
    }

    @Test
    public void deveAplicarFreteInterior() {
        Pedido pedido = new Pedido(20, 5, 20.0, true, false, true);
        double total = ps.CalculaPreco(pedido);
        // subtotal = 100 -> desconto 10 -> total = 90 -> +30 frete = 120
        assertEquals(120, total, DELTA);
    }

    @Test
    public void deveAplicarTodasAsRegrasJuntas() {
        Pedido pedido = new Pedido(100, 15, 30.0, true, true, true);
        double total = ps.CalculaPreco(pedido);
        /*
           subtotal = 450 | cupom = 45 | total = 405
           ICMS = +18% = 405 * 1.18 = 477.9
           FRETE GRATIS!
        */
        assertEquals(477.9, total, DELTA);
    }

}
