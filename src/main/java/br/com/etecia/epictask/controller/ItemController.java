package br.com.etecia.epictask.controller;
import br.com.etecia.epictask.model.Item;
import br.com.etecia.epictask.repository.ItemRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class ItemController {

    private final ItemRepository repository;

    public ItemController(ItemRepository repository) {
        this.repository = repository;
    }

    // Página principal
    @GetMapping("/")
    public String index(Model model) {
        model.addAttribute("itens", repository.findAll());
        model.addAttribute("novoItem", new Item());
        return "index";
    }

    // Adicionar item
    @PostMapping("/add")
    public String addItem(@ModelAttribute Item item) {
        repository.save(item);
        return "redirect:/";
    }

    // Marcar como comprado
    @GetMapping("/comprar/{id}")
    public String comprarItem(@PathVariable Long id) {
        Item item = repository.findById(id).orElseThrow();
     
item.setComprado (true);

    repository.save(item);
        return "redirect:/";
    }

    // Deletar item
    @GetMapping("/delete/{id}")
    public String deleteItem(@PathVariable Long id) {
        repository.deleteById(id);
        return "redirect:/";
    }
}
