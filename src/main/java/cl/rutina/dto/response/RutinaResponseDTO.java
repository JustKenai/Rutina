package cl.rutina.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor

public class RutinaResponseDTO {

    private Long id;
    private String socio;
    private String entrenador;
    private String descripcion;

}
