package catolica.demo.controller;

import java.net.URI;
import java.util.ArrayList;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import catolica.demo.controller.dto.ClienteRequest;
import catolica.demo.controller.dto.ClienteResponse;
import catolica.demo.model.Cliente;
import catolica.demo.persistence.ClienteRepository;

@RestController
@RequestMapping("/clientes")
public class ClienteController {

	private final ClienteRepository clienteRepository;

	public ClienteController(ClienteRepository clienteRepository) {
		this.clienteRepository = clienteRepository;
	}

	@PostMapping
	public ResponseEntity<ClienteResponse> criar(@RequestBody ClienteRequest request) {
		if (request == null) {
			throw new IllegalArgumentException("Dados do cliente sao obrigatorios.");
		}
		Cliente cliente = new Cliente(request.getNome(), request.getEmail());
		if (clienteRepository.existsByEmail(cliente.getEmail())) {
			throw new ResponseStatusException(HttpStatus.CONFLICT, "Email ja cadastrado.");
		}
		Cliente salvo = clienteRepository.save(cliente);
		return ResponseEntity.created(URI.create("/clientes/" + salvo.getId())).body(ClienteResponse.from(salvo));
	}

	@GetMapping
	public List<ClienteResponse> listar() {
		List<ClienteResponse> clientes = new ArrayList<>();
		for (Cliente cliente : clienteRepository.findAll()) {
			clientes.add(ClienteResponse.from(cliente));
		}
		return clientes;
	}

	@GetMapping("/{id}")
	public ClienteResponse buscar(@PathVariable Long id) {
		Cliente cliente = clienteRepository.findById(id)
				.orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Cliente nao encontrado."));
		return ClienteResponse.from(cliente);
	}
}
