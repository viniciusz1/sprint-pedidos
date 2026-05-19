package catolica.demo.controller.dto;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import catolica.demo.model.ItemPedido;
import catolica.demo.model.Pedido;

public class PedidoResponse {

	private final Long id;
	private final ClienteResponse cliente;
	private final List<ItemPedidoResponse> itens;
	private final BigDecimal total;

	public PedidoResponse(Long id, ClienteResponse cliente, List<ItemPedidoResponse> itens, BigDecimal total) {
		this.id = id;
		this.cliente = cliente;
		this.itens = itens;
		this.total = total;
	}

	public static PedidoResponse from(Pedido pedido) {
		List<ItemPedidoResponse> itens = new ArrayList<>();
		for (ItemPedido item : pedido.getItens()) {
			itens.add(ItemPedidoResponse.from(item));
		}
		return new PedidoResponse(
				pedido.getId(),
				ClienteResponse.from(pedido.getCliente()),
				itens,
				pedido.getTotal()
		);
	}

	public Long getId() {
		return id;
	}

	public ClienteResponse getCliente() {
		return cliente;
	}

	public List<ItemPedidoResponse> getItens() {
		return itens;
	}

	public BigDecimal getTotal() {
		return total;
	}
}
