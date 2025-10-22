package Caso1.demo.controllers;
import Caso1.demo.domain.Libro;
import Caso1.demo.service.LibroService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import java.util.List;

@Controller
public class HomeController {
    
    private final LibroService libroService;
    
    public HomeController(LibroService libroService) {
        this.libroService = libroService;
    }
    
    @GetMapping("/")
    public String home(Model model) {
        List<Libro> librosDestacados = libroService.obtenerDisponibles();
        if (!librosDestacados.isEmpty()) {
            model.addAttribute("libroDestacado", librosDestacados.get(0));
        }
        return "index";
    }
}
