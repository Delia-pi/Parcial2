package co.edu.usco.parcial2.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import co.edu.usco.parcial2.entity.Medico;
import co.edu.usco.parcial2.repository.MedicoRepository;

@Service
public class DoctorService {

    @Autowired
    private MedicoRepository medicoRepository;

    public List<Medico> obtenerTodos() {
        return medicoRepository.findAll();
    }

    public Medico obtenerPorId(Integer id) {
        return medicoRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Medico no encontrado"));
    }

    public void guardar(Medico medico) {
        medicoRepository.save(medico);
    }

    public void eliminar(Integer id) {
        medicoRepository.deleteById(id);
    }
}