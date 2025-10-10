package ifpb.edu.br.service;

import ifpb.edu.br.model.Tarefa;
import ifpb.edu.br.repository.TarefaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TarefaService {

    private final TarefaRepository repo;

    public TarefaService(TarefaRepository repo) {
        this.repo = repo;
    }

    // Listar todas as tarefas
    public List<Tarefa> listar() {
        return repo.findAll();
    }

    // Salvar ou atualizar tarefa
    public Tarefa salvar(Tarefa tarefa) {
        return repo.save(tarefa);
    }

    // Buscar tarefa por id
    public Tarefa buscar(Long id) {
        return repo.findById(id).orElse(null);
    }

    // Excluir tarefa
    public void excluir(Long id) {
        repo.deleteById(id);
    }
}
