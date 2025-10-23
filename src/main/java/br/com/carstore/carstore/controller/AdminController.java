package br.com.carstore.carstore.controller;

import br.com.carstore.carstore.model.Carro;
import br.com.carstore.carstore.repository.CarroRepository;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/admin")
public class AdminController {

    @Autowired
    private CarroRepository carroRepository;

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("carros", carroRepository.findAll());
        model.addAttribute("carro", new Carro());
        return "admin";
    }

    @PostMapping
    public String salvar(@Valid @ModelAttribute("carro") Carro carro,
                         BindingResult result, Model model) {
        if (result.hasErrors()) {
            model.addAttribute("carros", carroRepository.findAll());
            return "admin";
        }
        carroRepository.save(carro);
        return "redirect:/admin";
    }

    @PostMapping("/delete/{id}")
    public String excluir(@PathVariable Long id) {
        carroRepository.deleteById(id);
        return "redirect:/admin";
    }
}
