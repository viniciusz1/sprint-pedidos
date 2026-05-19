package catolica.demo.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class ClienteTest {

	@Test
	void deveNormalizarEmailDoCliente() {
		Cliente cliente = new Cliente(" Ana Silva ", " ANA@LOJA.COM ");

		assertEquals("Ana Silva", cliente.getNome());
		assertEquals("ana@loja.com", cliente.getEmail());
	}

	@Test
	void deveRejeitarEmailInvalido() {
		assertThrows(IllegalArgumentException.class, () -> new Cliente("Ana Silva", "ana-loja.com"));
	}
}
