package catolica.demo.persistence;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import catolica.demo.model.Pedido;

public interface PedidoRepository extends JpaRepository<Pedido, Long> {

	@EntityGraph(attributePaths = {"cliente", "itens", "itens.produto"})
	@Query("select p from Pedido p where p.id = :id")
	Optional<Pedido> buscarCompletoPorId(@Param("id") Long id);

	@EntityGraph(attributePaths = {"cliente", "itens", "itens.produto"})
	@Query("select distinct p from Pedido p")
	List<Pedido> buscarTodosCompletos();
}
