package co.edu.usco.parcial2.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "consultas")
@Data
public class Cita {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "consulta_id")
    private Integer consultaId;

    @Column(nullable = false, length = 40)
    private String nombrePaciente;

    @Column(nullable = false, length = 100)
    private String motivoConsulta;

    @Column(nullable = false)
    private Integer numeroConsultorio;

    @Column(nullable = false)
    private String horarioInicio;

    @Column(nullable = false)
    private String horarioFin;

    @ManyToOne
    @JoinColumn(name = "medico_id")
    private Medico medico;
}