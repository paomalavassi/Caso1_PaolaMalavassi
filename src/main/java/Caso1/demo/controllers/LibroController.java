package Caso1.demo.controllers;
import Caso1.demo.domain.Libro;
import Caso1.demo.service.CategoriaService;
import Caso1.demo.service.LibroService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@Controller
@RequestMapping("/libros")
public class LibroController {
    
    private final LibroService libroService;
    private final CategoriaService categoriaService;
    
    public LibroController(LibroService libroService, CategoriaService categoriaService) {
        this.libroService = libroService;
        this.categoriaService = categoriaService;
    }
    
    @GetMapping
    public String listarLibros(Model model) {
        List<Libro> libros = libroService.obtenerTodos();
        model.addAttribute("libros", libros);
        return "libros/lista";
    }
    
    @GetMapping("/nuevo")
    public String mostrarFormularioNuevo(Model model) {
        model.addAttribute("libro", new Libro());
        model.addAttribute("categorias", categoriaService.obtenerTodas());
        return "libros/formulario";
    }
    
    @PostMapping("/guardar")
    public String guardarLibro(@ModelAttribute Libro libro) {
        libroService.guardar(libro);
        return "redirect:/libros";
    }
    
    @GetMapping("/editar/{id}")
    public String mostrarFormularioEditar(@PathVariable Long id, Model model) {
        libroService.obtenerPorId(id).ifPresent(libro -> model.addAttribute("libro", libro));
        model.addAttribute("categorias", categoriaService.obtenerTodas());
        return "libros/formulario";
    }
    
    @GetMapping("/eliminar/{id}")
    public String eliminarLibro(@PathVariable Long id) {
        libroService.eliminar(id);
        return "redirect:/libros";
    }
}