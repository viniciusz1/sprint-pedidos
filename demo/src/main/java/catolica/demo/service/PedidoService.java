package catolica.demo.service;

import java.util.List;
import java.util.NoSuchElementException;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import catolica.demo.controller.dto.ItemPedidoRequest;
import catolica.demo.controller.dto.PedidoRequest;
import catolica.demo.model.Cliente;
import catolica.demo.model.Pedido;
import catolica.demo.model.Produto;
import catolica.demo.persistence.ClienteRepository;
import catolica.demo.persistence.PedidoRepository;
import catolica.demo.persistence.ProdutoRepository;

@Service
public class PedidoService {

	private final PedidoRepository pedidoRepository;
	private final ClienteRepository clienteRepository;
	private final ProdutoRepository produtoRepository;

	public PedidoService(PedidoRepository pedidoRepository, ClienteRepository clienteRepository, ProdutoRepository produtoRepository) {
		this.pedidoRepository = pedidoRepository;
		this.clienteRepository = clienteRepository;
		this.produtoRepository = produtoRepository;
	}

	@Transactional
	public Pedido criar(PedidoRequest request) {
		if (request == null) {
			throw new IllegalArgumentException("Dados do pedido sao obrigatorios.");
		}
		if (request.getClienteId() == null) {
			throw new IllegalArgumentException("Cliente do pedido e obrigatorio.");
		}
		if (request.getItens() == null || request.getItens().isEmpty()) {
			throw new IllegalArgumentException("Pedido deve possuir ao menos um item.");
		}

		Cliente cliente = clienteRepository.findById(request.getClienteId())
				.orElseThrow(() -> new NoSuchElementException("Cliente nao encontrado."));
		Pedido pedido = new Pedido(cliente);

		for (ItemPedidoRequest itemRequest : request.getItens()) {
			if (itemRequest == null || itemRequest.getProdutoId() == null) {
				throw new IllegalArgumentException("Produto do item e obrigatorio.");
			}
			Produto produto = produtoRepository.findById(itemRequest.getProdutoId())
					.orElseThrow(() -> new NoSuchElementException("Produto nao encontrado."));
			pedido.adicionarItem(produto, itemRequest.getQuantidade());
		}

		pedido.validarEntrada();
		return pedidoRepository.save(pedido);
	}

	@Transactional(readOnly = true)
	public Pedido buscarPorId(Long id) {
		return pedidoRepository.buscarCompletoPorId(id)
				.orElseThrow(() -> new NoSuchElementException("Pedido nao encontrado."));
	}

	@Transactional(readOnly = true)
	public List<Pedido> listar() {
		return pedidoRepository.buscarTodosCompletos();
	}
}
