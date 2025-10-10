package ifpb.edu.br.service;

import ifpb.edu.br.model.DetalheProjeto;
import ifpb.edu.br.repository.DetalheProjetoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DetalheProjetoService {

    private final DetalheProjetoRepository repo;

    public DetalheProjetoService(DetalheProjetoRepository repo) {
        this.repo = repo;
    }

    // Listar todos os detalhes
    public List<DetalheProjeto> listar() {
        return repo.findAll();
    }

    // Salvar novo detalhe ou atualizar existente
    public DetalheProjeto salvar(DetalheProjeto detalhe) {
        return repo.save(detalhe);
    }

    // Buscar detalhe por id
    public DetalheProjeto buscar(Long id) {
        return repo.findById(id).orElse(null);
    }

    // Excluir detalhe
    public void excluir(Long id) {
        repo.deleteById(id);
    }
}
