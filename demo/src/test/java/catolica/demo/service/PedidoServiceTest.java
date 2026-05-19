package catolica.demo.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.Collections;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import catolica.demo.controller.dto.ItemPedidoRequest;
import catolica.demo.controller.dto.PedidoRequest;
import catolica.demo.model.Cliente;
import catolica.demo.model.Pedido;
import catolica.demo.model.Produto;
import catolica.demo.persistence.ClienteRepository;
import catolica.demo.persistence.PedidoRepository;
import catolica.demo.persistence.ProdutoRepository;

class PedidoServiceTest {

	private PedidoRepository pedidoRepository;
	private ClienteRepository clienteRepository;
	private ProdutoRepository produtoRepository;
	private PedidoService pedidoService;

	@BeforeEach
	void setUp() {
		pedidoRepository = mock(PedidoRepository.class);
		clienteRepository = mock(ClienteRepository.class);
		produtoRepository = mock(ProdutoRepository.class);
		pedidoService = new PedidoService(pedidoRepository, clienteRepository, produtoRepository);
	}

	@Test
	void deveCriarPedidoParaClienteComItens() {
		Cliente cliente = new Cliente("Ana Silva", "ana@loja.com");
		Produto cafe = new Produto("Cafe", new BigDecimal("10.00"));
		PedidoRequest request = pedidoRequest(1L, itemRequest(2L, 3));

		when(clienteRepository.findById(1L)).thenReturn(Optional.of(cliente));
		when(produtoRepository.findById(2L)).thenReturn(Optional.of(cafe));
		when(pedidoRepository.save(any(Pedido.class))).thenAnswer(invocation -> invocation.getArgument(0));

		Pedido pedido = pedidoService.criar(request);

		assertEquals(cliente, pedido.getCliente());
		assertEquals(1, pedido.getItens().size());
		assertEquals(0, new BigDecimal("30.00").compareTo(pedido.getTotal()));
	}

	@Test
	void deveRejeitarPedidoSemItens() {
		PedidoRequest request = new PedidoRequest();
		request.setClienteId(1L);
		request.setItens(Collections.emptyList());

		assertThrows(IllegalArgumentException.class, () -> pedidoService.criar(request));
	}

	private PedidoRequest pedidoRequest(Long clienteId, ItemPedidoRequest... itens) {
		PedidoRequest request = new PedidoRequest();
		request.setClienteId(clienteId);
		request.setItens(Arrays.asList(itens));
		return request;
	}

	private ItemPedidoRequest itemRequest(Long produtoId, int quantidade) {
		ItemPedidoRequest request = new ItemPedidoRequest();
		request.setProdutoId(produtoId);
		request.setQuantidade(quantidade);
		return request;
	}
}
