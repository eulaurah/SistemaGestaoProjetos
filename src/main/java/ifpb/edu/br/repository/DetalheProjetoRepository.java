package ifpb.edu.br.repository;

import ifpb.edu.br.model.DetalheProjeto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DetalheProjetoRepository extends JpaRepository<DetalheProjeto, Long> {
}
