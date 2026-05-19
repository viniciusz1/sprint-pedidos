package catolica.demo.persistence;

import org.springframework.data.jpa.repository.JpaRepository;

import catolica.demo.model.Produto;

public interface ProdutoRepository extends JpaRepository<Produto, Long> {
}
