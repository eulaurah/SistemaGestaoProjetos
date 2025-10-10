package ifpb.edu.br.controller;

import ifpb.edu.br.model.Projeto;
import ifpb.edu.br.service.ProjetoService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/projetos")
public class ProjetoController {

    private final ProjetoService service;

    public ProjetoController(ProjetoService service) {
        this.service = service;
    }

    // Listar projetos
    @GetMapping
    public String listar(Model model) {
        model.addAttribute("projetos", service.listar());
        return "projetos/list";
    }

    // Abrir formulário para novo projeto
    @GetMapping("/form")
    public String novoForm(Model model) {
        model.addAttribute("projeto", new Projeto());
        return "projetos/form";
    }

    // Abrir formulário para editar projeto
    @GetMapping("/form/{id}")
    public String editarForm(@PathVariable Long id, Model model) {
        model.addAttribute("projeto", service.buscar(id));
        return "projetos/form";
    }

    // Salvar novo projeto ou atualizar existente
    @PostMapping("/salvar")
    public String salvar(@ModelAttribute Projeto projeto) {
        service.salvar(projeto);
        return "redirect:/projetos";
    }

    // Visualizar projeto
    @GetMapping("/ver/{id}")
    public String ver(@PathVariable Long id, Model model) {
        model.addAttribute("projeto", service.buscar(id));
        return "projetos/view";
    }

    // Deletar projeto
    @GetMapping("/delete/{id}")
    public String deletar(@PathVariable Long id) {
        service.excluir(id);
        return "redirect:/projetos";
    }
}
