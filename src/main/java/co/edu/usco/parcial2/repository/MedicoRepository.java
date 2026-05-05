package co.edu.usco.parcial2.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import co.edu.usco.parcial2.entity.Medico;

@Repository
public interface MedicoRepository extends JpaRepository<Medico, Integer> {
}