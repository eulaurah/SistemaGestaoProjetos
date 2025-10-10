package ifpb.edu.br.repository;

import ifpb.edu.br.model.DetalheProjeto;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UsuarioRepository extends JpaRepository<DetalheProjeto, Long> {
	
}
