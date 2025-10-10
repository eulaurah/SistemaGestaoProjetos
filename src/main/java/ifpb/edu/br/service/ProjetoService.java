package ifpb.edu.br.service;

import ifpb.edu.br.model.Projeto;
import ifpb.edu.br.repository.ProjetoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProjetoService {
    private final ProjetoRepository repo;

    public ProjetoService(ProjetoRepository repo) {
        this.repo = repo;
    }

    public List<Projeto> listar() { 
    	return repo.findAll(); 
    }
    
    public Projeto salvar(Projeto p) { 
    	return repo.save(p); 
    }
    
    public Projeto buscar(Long id) { 
    	return repo.findById(id).orElse(null); 
    }
    
    public void excluir(Long id) {
    	repo.deleteById(id); 
    }
    
}
