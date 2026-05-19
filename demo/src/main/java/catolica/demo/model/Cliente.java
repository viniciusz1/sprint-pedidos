package catolica.demo.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;

@Entity
@Table(
		name = "clientes",
		uniqueConstraints = @UniqueConstraint(name = "uk_clientes_email", columnNames = "email")
)
public class Cliente {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@Column(nullable = false, length = 120)
	private String nome;

	@Column(nullable = false, unique = true, length = 160)
	private String email;

	protected Cliente() {
	}

	public Cliente(String nome, String email) {
		setNome(nome);
		setEmail(email);
	}

	public Long getId() {
		return id;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		if (isBlank(nome)) {
			throw new IllegalArgumentException("Nome do cliente e obrigatorio.");
		}
		this.nome = nome.trim();
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		if (isBlank(email) || !email.contains("@")) {
			throw new IllegalArgumentException("Email do cliente e obrigatorio e deve ser valido.");
		}
		this.email = email.trim().toLowerCase();
	}

	private boolean isBlank(String value) {
		return value == null || value.trim().isEmpty();
	}
}
