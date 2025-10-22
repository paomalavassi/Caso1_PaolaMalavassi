package Caso1.demo.controllers;
import Caso1.demo.domain.Queja;
import Caso1.demo.domain.TipoQueja;
import Caso1.demo.service.QuejaService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@Controller
@RequestMapping("/quejas")
public class QuejaController {
    
    private final QuejaService quejaService;
    
    public QuejaController(QuejaService quejaService) {
        this.quejaService = quejaService;
    }
    
    @GetMapping
    public String mostrarFormulario(Model model) {
        model.addAttribute("queja", new Queja());
        model.addAttribute("tiposQueja", TipoQueja.values());
        return "quejas/formulario";
    }
    
    @PostMapping("/guardar")
    public String guardarQueja(@ModelAttribute Queja queja) {
        quejaService.guardar(queja);
        return "redirect:/quejas?exito=true";
    }
    
    @GetMapping("/listar")
    public String listarQuejas(Model model) {
        List<Queja> quejas = quejaService.obtenerTodas();
        model.addAttribute("quejas", quejas);
        return "quejas/lista";
    }
}