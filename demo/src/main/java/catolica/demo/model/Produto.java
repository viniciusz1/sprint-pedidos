package catolica.demo.model;

import java.math.BigDecimal;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "produtos")
public class Produto {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@Column(nullable = false, length = 120)
	private String nome;

	@Column(nullable = false, precision = 12, scale = 2)
	private BigDecimal precoAtual;

	protected Produto() {
	}

	public Produto(String nome, BigDecimal precoAtual) {
		setNome(nome);
		setPrecoAtual(precoAtual);
	}

	public Long getId() {
		return id;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		if (isBlank(nome)) {
			throw new IllegalArgumentException("Nome do produto e obrigatorio.");
		}
		this.nome = nome.trim();
	}

	public BigDecimal getPrecoAtual() {
		return precoAtual;
	}

	public void setPrecoAtual(BigDecimal precoAtual) {
		if (precoAtual == null || precoAtual.compareTo(BigDecimal.ZERO) <= 0) {
			throw new IllegalArgumentException("Preco atual do produto deve ser maior que zero.");
		}
		this.precoAtual = precoAtual;
	}

	private boolean isBlank(String value) {
		return value == null || value.trim().isEmpty();
	}
}
