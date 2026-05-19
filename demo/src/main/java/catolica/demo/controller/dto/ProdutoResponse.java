package catolica.demo.controller.dto;

import java.math.BigDecimal;

import catolica.demo.model.Produto;

public class ProdutoResponse {

	private final Long id;
	private final String nome;
	private final BigDecimal precoAtual;

	public ProdutoResponse(Long id, String nome, BigDecimal precoAtual) {
		this.id = id;
		this.nome = nome;
		this.precoAtual = precoAtual;
	}

	public static ProdutoResponse from(Produto produto) {
		return new ProdutoResponse(produto.getId(), produto.getNome(), produto.getPrecoAtual());
	}

	public Long getId() {
		return id;
	}

	public String getNome() {
		return nome;
	}

	public BigDecimal getPrecoAtual() {
		return precoAtual;
	}
}
