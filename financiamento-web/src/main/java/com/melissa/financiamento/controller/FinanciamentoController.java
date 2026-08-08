package com.melissa.financiamento.controller;

import com.melissa.financiamento.model.Financiamento;
import com.melissa.financiamento.service.FinanciamentoService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/financiamentos")
public class FinanciamentoController {

    private final FinanciamentoService service;

    public FinanciamentoController(FinanciamentoService service) {
        this.service = service;
    }

    @GetMapping
    public String listar(Model model) {
        List<Financiamento> financiamentos = service.listarTodos();
        model.addAttribute("financiamentos", financiamentos);
        model.addAttribute("totalImoveis", service.somarValorImoveis(financiamentos));
        model.addAttribute("totalFinanciamentos", service.somarValorFinanciamentos(financiamentos));
        return "lista";
    }

    @GetMapping("/novo")
    public String novoFormulario(Model model) {
        model.addAttribute("financiamento", new Financiamento());
        return "formulario";
    }

    @GetMapping("/{id}/editar")
    public String editarFormulario(@PathVariable Long id, Model model) {
        model.addAttribute("financiamento", service.buscarPorId(id));
        return "formulario";
    }

    @PostMapping
    public String salvar(@Valid @ModelAttribute("financiamento") Financiamento financiamento,
                          BindingResult resultado) {
        if (resultado.hasErrors()) {
            return "formulario";
        }
        service.salvar(financiamento);
        return "redirect:/financiamentos";
    }

    @PostMapping("/{id}/excluir")
    public String excluir(@PathVariable Long id) {
        service.excluir(id);
        return "redirect:/financiamentos";
    }
}
