package catolica.demo.controller;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.server.ResponseStatusException;

import catolica.demo.controller.dto.ClienteRequest;
import catolica.demo.controller.dto.ClienteResponse;
import catolica.demo.model.Cliente;
import catolica.demo.persistence.ClienteRepository;

class ClienteControllerTest {

	private ClienteRepository clienteRepository;
	private ClienteController clienteController;

	@BeforeEach
	void setUp() {
		clienteRepository = mock(ClienteRepository.class);
		clienteController = new ClienteController(clienteRepository);
	}

	@Test
	void deveCriarCliente() {
		ClienteRequest request = new ClienteRequest();
		request.setNome("Ana Silva");
		request.setEmail("ana@loja.com");

		when(clienteRepository.existsByEmail("ana@loja.com")).thenReturn(false);
		when(clienteRepository.save(any(Cliente.class))).thenAnswer(invocation -> invocation.getArgument(0));

		ResponseEntity<ClienteResponse> response = clienteController.criar(request);

		assertEquals(HttpStatus.CREATED, response.getStatusCode());
		assertEquals("Ana Silva", response.getBody().getNome());
		assertEquals("ana@loja.com", response.getBody().getEmail());
	}

	@Test
	void deveRejeitarEmailDuplicado() {
		ClienteRequest request = new ClienteRequest();
		request.setNome("Ana Silva");
		request.setEmail("ana@loja.com");

		when(clienteRepository.existsByEmail("ana@loja.com")).thenReturn(true);

		ResponseStatusException exception = assertThrows(ResponseStatusException.class, () -> clienteController.criar(request));

		assertEquals(HttpStatus.CONFLICT, exception.getStatusCode());
	}
}
