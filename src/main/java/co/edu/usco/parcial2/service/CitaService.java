package co.edu.usco.parcial2.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import co.edu.usco.parcial2.entity.Cita;
import co.edu.usco.parcial2.entity.Medico;
import co.edu.usco.parcial2.repository.CitaRepository;
import co.edu.usco.parcial2.repository.MedicoRepository;

@Service
public class CitaService {

    @Autowired
    private CitaRepository citaRepository;

    @Autowired
    private MedicoRepository medicoRepository;

    public List<Cita> obtenerTodas() {
        return citaRepository.findAll();
    }

    public List<Cita> obtenerPorMedico(Integer medicoId) {
        return citaRepository.findByMedico_MedicoId(medicoId);
    }
    
    public List<Cita> obtenerPorNombrePaciente(String nombrePaciente) {
        return citaRepository.findBynombrePaciente(nombrePaciente);
    }

    public void guardarDirecto(Cita cita) {
        citaRepository.save(cita);
    }

    public List<Medico> obtenerMedicos() {
        return medicoRepository.findAll();
    }

    public Cita obtenerPorId(Integer id) {
        return citaRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Cita no encontrada"));
    }

    public void guardar(Cita cita, Integer medicoId) {
        Medico medico = medicoRepository.findById(medicoId)
            .orElseThrow(() -> new RuntimeException("Medico no encontrado"));
        cita.setMedico(medico);
        citaRepository.save(cita);
    }

    public void eliminar(Integer id) {
        citaRepository.deleteById(id);
    }
}