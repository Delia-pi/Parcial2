package co.edu.usco.parcial2.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import co.edu.usco.parcial2.entity.Medico;
import co.edu.usco.parcial2.service.DoctorService;

@Controller
@RequestMapping("/medicos")
public class MedicoController {

    @Autowired
    private DoctorService medicoService;

    @GetMapping
    public String lista(Model model) {
        model.addAttribute("medicos", medicoService.obtenerTodos());
        return "medicos/lista";
    }

    @GetMapping("/new")
    public String nuevaForm(Model model) {
        model.addAttribute("medico", new Medico());
        return "medicos/form";
    }

    @PostMapping("/new")
    public String guardar(@ModelAttribute Medico medico) {
        medicoService.guardar(medico);
        return "redirect:/medicos";
    }

    @GetMapping("/edit/{id}")
    public String editarForm(@PathVariable Integer id, Model model) {
        model.addAttribute("medico", medicoService.obtenerPorId(id));
        return "medicos/form";
    }

    @PostMapping("/edit/{id}")
    public String editar(@PathVariable Integer id,
                         @ModelAttribute Medico medico) {
        medico.setMedicoId(id);
        medicoService.guardar(medico);
        return "redirect:/medicos";
    }

    @GetMapping("/delete/{id}")
    public String eliminar(@PathVariable Integer id) {
        medicoService.eliminar(id);
        return "redirect:/medicos";
    }
}