package ifpb.edu.br.repository;

import ifpb.edu.br.model.Tarefa;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TarefaRepository extends JpaRepository<Tarefa, Long> {
	
}
