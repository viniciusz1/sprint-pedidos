package catolica.demo.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.math.BigDecimal;

import org.junit.jupiter.api.Test;

class PedidoTest {

	@Test
	void devePreservarPrecoDoProdutoNoMomentoDoPedido() {
		Cliente cliente = new Cliente("Ana Silva", "ana@loja.com");
		Produto cafe = new Produto("Cafe", new BigDecimal("10.00"));
		Pedido pedido = new Pedido(cliente);

		pedido.adicionarItem(cafe, 2);
		cafe.setPrecoAtual(new BigDecimal("12.00"));

		assertEquals(0, new BigDecimal("10.00").compareTo(pedido.getItens().get(0).getPrecoUnitario()));
		assertEquals(0, new BigDecimal("20.00").compareTo(pedido.getTotal()));
	}

	@Test
	void deveRejeitarPedidoSemItensComoEntradaValida() {
		Cliente cliente = new Cliente("Ana Silva", "ana@loja.com");
		Pedido pedido = new Pedido(cliente);

		assertThrows(IllegalArgumentException.class, pedido::validarEntrada);
	}

	@Test
	void deveRejeitarItemComQuantidadeMenorQueUm() {
		Cliente cliente = new Cliente("Ana Silva", "ana@loja.com");
		Produto cafe = new Produto("Cafe", new BigDecimal("10.00"));
		Pedido pedido = new Pedido(cliente);

		assertThrows(IllegalArgumentException.class, () -> pedido.adicionarItem(cafe, 0));
	}
}
