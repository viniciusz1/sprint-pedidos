package catolica.demo.controller;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import java.math.BigDecimal;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import catolica.demo.controller.dto.PedidoRequest;
import catolica.demo.controller.dto.PedidoResponse;
import catolica.demo.model.Cliente;
import catolica.demo.model.Pedido;
import catolica.demo.model.Produto;
import catolica.demo.service.PedidoService;

class PedidoControllerTest {

	private PedidoService pedidoService;
	private PedidoController pedidoController;

	@BeforeEach
	void setUp() {
		pedidoService = mock(PedidoService.class);
		pedidoController = new PedidoController(pedidoService);
	}

	@Test
	void deveCriarPedido() {
		PedidoRequest request = new PedidoRequest();
		Cliente cliente = new Cliente("Ana Silva", "ana@loja.com");
		Produto cafe = new Produto("Cafe", new BigDecimal("10.00"));
		Pedido pedido = new Pedido(cliente);
		pedido.adicionarItem(cafe, 2);

		when(pedidoService.criar(request)).thenReturn(pedido);

		ResponseEntity<PedidoResponse> response = pedidoController.criar(request);

		assertEquals(HttpStatus.CREATED, response.getStatusCode());
		assertEquals("Ana Silva", response.getBody().getCliente().getNome());
		assertEquals(0, new BigDecimal("20.00").compareTo(response.getBody().getTotal()));
	}
}
