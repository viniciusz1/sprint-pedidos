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

import catolica.demo.controller.dto.ProdutoRequest;
import catolica.demo.controller.dto.ProdutoResponse;
import catolica.demo.model.Produto;
import catolica.demo.persistence.ProdutoRepository;

@RestController
@RequestMapping("/produtos")
public class ProdutoController {

	private final ProdutoRepository produtoRepository;

	public ProdutoController(ProdutoRepository produtoRepository) {
		this.produtoRepository = produtoRepository;
	}

	@PostMapping
	public ResponseEntity<ProdutoResponse> criar(@RequestBody ProdutoRequest request) {
		if (request == null) {
			throw new IllegalArgumentException("Dados do produto sao obrigatorios.");
		}
		Produto produto = new Produto(request.getNome(), request.getPrecoAtual());
		Produto salvo = produtoRepository.save(produto);
		return ResponseEntity.created(URI.create("/produtos/" + salvo.getId())).body(ProdutoResponse.from(salvo));
	}

	@GetMapping
	public List<ProdutoResponse> listar() {
		List<ProdutoResponse> produtos = new ArrayList<>();
		for (Produto produto : produtoRepository.findAll()) {
			produtos.add(ProdutoResponse.from(produto));
		}
		return produtos;
	}

	@GetMapping("/{id}")
	public ProdutoResponse buscar(@PathVariable Long id) {
		Produto produto = produtoRepository.findById(id)
				.orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Produto nao encontrado."));
		return ProdutoResponse.from(produto);
	}
}
