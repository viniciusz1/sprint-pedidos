package catolica.demo.controller.dto;

import java.math.BigDecimal;

import catolica.demo.model.ItemPedido;

public class ItemPedidoResponse {

	private final Long id;
	private final ProdutoResponse produto;
	private final int quantidade;
	private final BigDecimal precoUnitario;
	private final BigDecimal subtotal;

	public ItemPedidoResponse(Long id, ProdutoResponse produto, int quantidade, BigDecimal precoUnitario, BigDecimal subtotal) {
		this.id = id;
		this.produto = produto;
		this.quantidade = quantidade;
		this.precoUnitario = precoUnitario;
		this.subtotal = subtotal;
	}

	public static ItemPedidoResponse from(ItemPedido itemPedido) {
		return new ItemPedidoResponse(
				itemPedido.getId(),
				ProdutoResponse.from(itemPedido.getProduto()),
				itemPedido.getQuantidade(),
				itemPedido.getPrecoUnitario(),
				itemPedido.getSubtotal()
		);
	}

	public Long getId() {
		return id;
	}

	public ProdutoResponse getProduto() {
		return produto;
	}

	public int getQuantidade() {
		return quantidade;
	}

	public BigDecimal getPrecoUnitario() {
		return precoUnitario;
	}

	public BigDecimal getSubtotal() {
		return subtotal;
	}
}
