package ifpb.edu.br.controller;

import ifpb.edu.br.model.DetalheProjeto;
import ifpb.edu.br.model.Projeto;
import ifpb.edu.br.model.Usuario;
import ifpb.edu.br.service.DetalheProjetoService;
import ifpb.edu.br.service.ProjetoService;
import ifpb.edu.br.service.UsuarioService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/detalhes")
public class DetalheProjetoController {

    private final DetalheProjetoService detalheService;
    private final ProjetoService projetoService;
    private final UsuarioService usuarioService;

    public DetalheProjetoController(DetalheProjetoService detalheService,
                                    ProjetoService projetoService,
                                    UsuarioService usuarioService) {
        this.detalheService = detalheService;
        this.projetoService = projetoService;
        this.usuarioService = usuarioService;
    }

    // --- Listar todos os detalhes ---
    @GetMapping
    public String listar(Model model) {
        List<DetalheProjeto> detalhes = detalheService.listar();
        model.addAttribute("detalhes", detalhes);
        return "detalheProjeto/list";
    }

    // --- Abrir formulário para novo detalhe ---
    @GetMapping("/form")
    public String novoForm(Model model) {
        model.addAttribute("detalheProjeto", new DetalheProjeto());
        model.addAttribute("projetos", projetoService.listar());
        model.addAttribute("usuarios", usuarioService.listar());
        return "detalheProjeto/form";
    }

    // --- Abrir formulário para editar detalhe ---
    @GetMapping("/form/{id}")
    public String editarForm(@PathVariable Long id, Model model) {
        DetalheProjeto detalhe = detalheService.buscar(id);
        model.addAttribute("detalheProjeto", detalhe);
        model.addAttribute("projetos", projetoService.listar());
        model.addAttribute("usuarios", usuarioService.listar());
        return "detalheProjeto/form";
    }

    // --- Salvar novo detalhe ou atualizar existente ---
    @PostMapping("/salvar")
    public String salvar(@ModelAttribute DetalheProjeto detalheProjeto) {
        detalheService.salvar(detalheProjeto);
        return "redirect:/detalhes";
    }

    // --- Visualizar detalhe ---
    @GetMapping("/ver/{id}")
    public String ver(@PathVariable Long id, Model model) {
        DetalheProjeto detalhe = detalheService.buscar(id);
        model.addAttribute("detalheProjeto", detalhe);
        return "detalheProjeto/view";
    }

    // --- Deletar detalhe ---
    @GetMapping("/delete/{id}")
    public String deletar(@PathVariable Long id) {
        detalheService.excluir(id);
        return "redirect:/detalhes";
    }
}
