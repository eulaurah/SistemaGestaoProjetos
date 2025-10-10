package ifpb.edu.br.repository;

import ifpb.edu.br.model.Projeto;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProjetoRepository extends JpaRepository<Projeto, Long> {
	
}
