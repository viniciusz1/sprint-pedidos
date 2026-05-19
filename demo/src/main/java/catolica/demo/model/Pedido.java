package catolica.demo.model;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "pedidos")
public class Pedido {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@ManyToOne(fetch = FetchType.LAZY, optional = false)
	@JoinColumn(name = "cliente_id", nullable = false)
	private Cliente cliente;

	@OneToMany(mappedBy = "pedido", cascade = CascadeType.ALL, orphanRemoval = true)
	private List<ItemPedido> itens = new ArrayList<>();

	protected Pedido() {
	}

	public Pedido(Cliente cliente) {
		if (cliente == null) {
			throw new IllegalArgumentException("Cliente do pedido e obrigatorio.");
		}
		this.cliente = cliente;
	}

	public Long getId() {
		return id;
	}

	public Cliente getCliente() {
		return cliente;
	}

	public List<ItemPedido> getItens() {
		return Collections.unmodifiableList(itens);
	}

	public void adicionarItem(Produto produto, int quantidade) {
		itens.add(new ItemPedido(this, produto, quantidade));
	}

	public void validarEntrada() {
		if (itens.isEmpty()) {
			throw new IllegalArgumentException("Pedido deve possuir ao menos um item.");
		}
	}

	public BigDecimal getTotal() {
		BigDecimal total = BigDecimal.ZERO;
		for (ItemPedido item : itens) {
			total = total.add(item.getSubtotal());
		}
		return total;
	}
}
