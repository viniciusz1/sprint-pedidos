package catolica.demo.controller;

import java.net.URI;
import java.util.ArrayList;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import catolica.demo.controller.dto.PedidoRequest;
import catolica.demo.controller.dto.PedidoResponse;
import catolica.demo.model.Pedido;
import catolica.demo.service.PedidoService;

@RestController
@RequestMapping("/pedidos")
public class PedidoController {

	private final PedidoService pedidoService;

	public PedidoController(PedidoService pedidoService) {
		this.pedidoService = pedidoService;
	}

	@PostMapping
	public ResponseEntity<PedidoResponse> criar(@RequestBody PedidoRequest request) {
		Pedido pedido = pedidoService.criar(request);
		return ResponseEntity.created(URI.create("/pedidos/" + pedido.getId())).body(PedidoResponse.from(pedido));
	}

	@GetMapping
	public List<PedidoResponse> listar() {
		List<PedidoResponse> pedidos = new ArrayList<>();
		for (Pedido pedido : pedidoService.listar()) {
			pedidos.add(PedidoResponse.from(pedido));
		}
		return pedidos;
	}

	@GetMapping("/{id}")
	public PedidoResponse buscar(@PathVariable Long id) {
		return PedidoResponse.from(pedidoService.buscarPorId(id));
	}
}
