package ifpb.edu.br.controller;

import ifpb.edu.br.model.Tarefa;
import ifpb.edu.br.model.Projeto;
import ifpb.edu.br.model.Usuario;
import ifpb.edu.br.service.TarefaService;
import ifpb.edu.br.service.ProjetoService;
import ifpb.edu.br.service.UsuarioService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/tarefas")
public class TarefaController {

    private final TarefaService tarefaService;
    private final ProjetoService projetoService;
    private final UsuarioService usuarioService;

    public TarefaController(TarefaService tarefaService,
                            ProjetoService projetoService,
                            UsuarioService usuarioService) {
        this.tarefaService = tarefaService;
        this.projetoService = projetoService;
        this.usuarioService = usuarioService;
    }

    // --- Listar todas as tarefas ---
    @GetMapping
    public String listar(Model model) {
        List<Tarefa> tarefas = tarefaService.listar();
        model.addAttribute("tarefas", tarefas);
        return "tarefas/list";
    }

    // --- Abrir formulário para nova tarefa ---
    @GetMapping("/nova")
    public String novaForm(Model model) {
        model.addAttribute("tarefa", new Tarefa());
        model.addAttribute("projetos", projetoService.listar());
        model.addAttribute("usuarios", usuarioService.listar());
        return "tarefas/form";
    }

    // --- Abrir formulário para editar tarefa existente ---
    @GetMapping("/nova/{id}")
    public String editarForm(@PathVariable Long id, Model model) {
        Tarefa tarefa = tarefaService.buscar(id);
        model.addAttribute("tarefa", tarefa);
        model.addAttribute("projetos", projetoService.listar());
        model.addAttribute("usuarios", usuarioService.listar());
        return "tarefas/form";
    }

    // --- Salvar nova ou atualizar tarefa ---
    @PostMapping("/salvar")
    public String salvar(@ModelAttribute Tarefa tarefa) {
        tarefaService.salvar(tarefa);
        return "redirect:/tarefas";
    }

    // --- Visualizar tarefa ---
    @GetMapping("/ver/{id}")
    public String ver(@PathVariable Long id, Model model) {
        Tarefa tarefa = tarefaService.buscar(id);
        model.addAttribute("tarefa", tarefa);
        return "tarefas/view";
    }

    // --- Deletar tarefa ---
    @GetMapping("/delete/{id}")
    public String deletar(@PathVariable Long id) {
        tarefaService.excluir(id);
        return "redirect:/tarefas";
    }
}
