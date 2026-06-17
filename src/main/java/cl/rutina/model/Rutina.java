package cl.rutina.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name="Rutina")

@Data
@NoArgsConstructor
@AllArgsConstructor

public class Rutina {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @JoinColumn(name = "socio_id", nullable = true)
    private Long socioId;

    @JoinColumn(name = "entrenador_id", nullable = false)
    private Long entrenadorId;

    @Column(nullable = false)
    private String descripcion;

}
