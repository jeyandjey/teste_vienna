package br.com.etecia.epictask.controller;

import br.com.etecia.epictask.model.Item;
import br.com.etecia.epictask.model.ListaCompras;
import br.com.etecia.epictask.repository.ItemRepository;
import br.com.etecia.epictask.repository.ListaComprasRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/listas")
public class ListaComprasController {

    @Autowired
    private ListaComprasRepository listaRepo;

    @Autowired
    private ItemRepository itemRepo;

    // Página inicial - mostra todas as listas
    @GetMapping
    public String listarListas(Model model) {
        model.addAttribute("listas", listaRepo.findAll());
        return "listas";
    }

    // Criar nova lista
    @PostMapping
    public String criarLista(@RequestParam String nome) {
        ListaCompras lista = new ListaCompras();
        lista.setNome(nome);
        listaRepo.save(lista);
        return "redirect:/listas";
    }

    // Adicionar item a uma lista
    @PostMapping("/{id}/itens")
    public String adicionarItem(@PathVariable Long id, @RequestParam String nome) {
        ListaCompras lista = listaRepo.findById(id).orElseThrow();
        Item item = new Item();
        item.setNome(nome);
        item.setComprado(false);
        item.setLista(lista);
        itemRepo.save(item);
        return "redirect:/listas";
    }

    // Marcar item como comprado/não comprado
    @PostMapping("/itens/{id}/toggle")
    public String toggleItem(@PathVariable Long id) {
        Item item = itemRepo.findById(id).orElseThrow();
        item.setComprado(!item.isComprado());
        itemRepo.save(item);
        return "redirect:/listas";
    }

    // Excluir lista inteira
    @PostMapping("/{id}/excluir")
    public String excluirLista(@PathVariable Long id) {
        listaRepo.deleteById(id);
        return "redirect:/listas";
    }
}
