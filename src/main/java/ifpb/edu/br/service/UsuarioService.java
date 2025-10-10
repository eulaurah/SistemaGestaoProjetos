package ifpb.edu.br.service;

import ifpb.edu.br.model.DetalheProjeto;
import ifpb.edu.br.repository.UsuarioRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class UsuarioService {
    private final UsuarioRepository repo;

    public UsuarioService(UsuarioRepository repo) { this.repo = repo; }

    public List<DetalheProjeto> listar() { 
    	return repo.findAll(); 
    }
    
    public DetalheProjeto salvar(DetalheProjeto u) { 
    	return repo.save(u); 
    }
    
    public DetalheProjeto buscar(Long id) { 
    	return repo.findById(id).orElse(null); 
    }
    
    public void excluir(Long id) { 
    	repo.deleteById(id); 
    }
    
}
