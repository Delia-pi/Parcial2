package co.edu.usco.parcial2.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import co.edu.usco.parcial2.entity.Cita;
import co.edu.usco.parcial2.entity.User;
import co.edu.usco.parcial2.service.CitaService;
import co.edu.usco.parcial2.service.UserService;

@Controller
@RequestMapping("/")
public class CitaController {

    @Autowired
    private CitaService citaService;

    @Autowired
    private UserService userService;

    @GetMapping("/")
    public String lista(Model model, Authentication authentication) {
        if (authentication == null) return "redirect:/login";

        boolean esMedico = authentication.getAuthorities().stream()
            .anyMatch(a -> a.getAuthority().equals("ROLE_MEDICO"));

        boolean esPaciente = authentication.getAuthorities().stream()
            .anyMatch(a -> a.getAuthority().equals("ROLE_PACIENTE"));

        List<Cita> citas;

        if (esMedico) {
            User usuario = userService.obtenerPorUsername(authentication.getName()).orElseThrow();
            citas = citaService.obtenerPorMedico(usuario.getMedico().getMedicoId());
        } else if (esPaciente) {
            citas = citaService.obtenerPorNombrePaciente(authentication.getName());
        } else {
            citas = citaService.obtenerTodas();
        }

        model.addAttribute("citas", citas);
        return "lista-citas";
    }

    @GetMapping("/citas/new")
    public String nuevaForm(Model model) {
        model.addAttribute("cita", new Cita());
        model.addAttribute("medicos", citaService.obtenerMedicos());
        return "citas/form";
    }

    @PostMapping("/citas/new")
    public String guardar(@ModelAttribute Cita cita,
                          @RequestParam Integer medicoId) {
        citaService.guardar(cita, medicoId);
        return "redirect:/";
    }

    @GetMapping("/citas/edit/{id}")
    public String editarForm(@PathVariable Integer id, Model model,
                             Authentication authentication) {
        Cita cita = citaService.obtenerPorId(id);

        boolean esPaciente = authentication.getAuthorities().stream()
            .anyMatch(a -> a.getAuthority().equals("ROLE_PACIENTE"));

        if (esPaciente && !cita.getNombrePaciente().equals(authentication.getName())) {
            return "redirect:/403";
        }

        model.addAttribute("cita", cita);
        model.addAttribute("medicos", citaService.obtenerMedicos());
        return "citas/form";
    }

    @PostMapping("/citas/edit/{id}")
    public String editar(@PathVariable Integer id,
                         @ModelAttribute Cita cita,
                         @RequestParam Integer medicoId,
                         Authentication authentication) {

        Cita existente = citaService.obtenerPorId(id);

        boolean esPaciente = authentication.getAuthorities().stream()
            .anyMatch(a -> a.getAuthority().equals("ROLE_PACIENTE"));

        if (esPaciente) {
            existente.setHorarioInicio(cita.getHorarioInicio());
            existente.setHorarioFin(cita.getHorarioFin());
            citaService.guardarDirecto(existente);
        } else {
            cita.setConsultaId(id);
            citaService.guardar(cita, medicoId);
        }

        return "redirect:/";
    }

    @GetMapping("/citas/delete/{id}")
    public String eliminar(@PathVariable Integer id) {
        citaService.eliminar(id);
        return "redirect:/";
    }
}