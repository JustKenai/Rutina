package cl.clase.RutinaTestMock;

import cl.rutina.dto.request.RutinaRequestDTO;
import cl.rutina.dto.response.RutinaResponseDTO;
import cl.rutina.model.Rutina;

public class RutinaServiceMock {

    public static Rutina crearRutina(Long id, Long socioId, Long entrenadorId, String descripcion) {
        return new Rutina(id, socioId, entrenadorId, descripcion);
    }

    public static RutinaRequestDTO crearRutinaRequest(Long socioId, Long entrenadorId, String descripcion) {
        return new RutinaRequestDTO(socioId, entrenadorId, descripcion);
    }

    public static RutinaResponseDTO crearRutinaResponse(Long id, String socioNombre, String entrenadorNombre, String descripcion) {
        return new RutinaResponseDTO(id, socioNombre, entrenadorNombre, descripcion);
    }


}
