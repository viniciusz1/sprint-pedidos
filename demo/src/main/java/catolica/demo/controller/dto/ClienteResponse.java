package catolica.demo.controller.dto;

import catolica.demo.model.Cliente;

public class ClienteResponse {

	private final Long id;
	private final String nome;
	private final String email;

	public ClienteResponse(Long id, String nome, String email) {
		this.id = id;
		this.nome = nome;
		this.email = email;
	}

	public static ClienteResponse from(Cliente cliente) {
		return new ClienteResponse(cliente.getId(), cliente.getNome(), cliente.getEmail());
	}

	public Long getId() {
		return id;
	}

	public String getNome() {
		return nome;
	}

	public String getEmail() {
		return email;
	}
}
