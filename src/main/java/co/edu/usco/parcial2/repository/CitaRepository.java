package co.edu.usco.parcial2.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import co.edu.usco.parcial2.entity.Cita;
import java.util.List;

@Repository
public interface CitaRepository extends JpaRepository<Cita, Integer> {
    List<Cita> findByMedico_MedicoId(Integer medicoId);

	List<Cita> findBynombrePaciente(String nombrePaciente);
}