package catolica.demo.controller.dto;

import java.math.BigDecimal;

public class ProdutoRequest {

	private String nome;
	private BigDecimal precoAtual;

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public BigDecimal getPrecoAtual() {
		return precoAtual;
	}

	public void setPrecoAtual(BigDecimal precoAtual) {
		this.precoAtual = precoAtual;
	}
}
