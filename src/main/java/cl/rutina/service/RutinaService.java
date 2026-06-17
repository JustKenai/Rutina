package cl.rutina.service;

import cl.rutina.dto.request.RutinaRequestDTO;
import cl.rutina.dto.response.RutinaResponseDTO;
import cl.rutina.model.Rutina;
import cl.rutina.repository.RutinaRepository;
import cl.rutina.webclient.EntrenadorClient;
import cl.rutina.webclient.SocioClient;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor

public class RutinaService {

    private final RutinaRepository rutinaRepository;
    private final EntrenadorClient entrenadorClient;
    private final SocioClient socioClient;

    private RutinaResponseDTO mapToDTO(Rutina rutina){
        Map<String, Object> entrenador = entrenadorClient.obtenerEntrenadorId(rutina.getEntrenadorId());
        Map<String, Object> socio = socioClient.obtenerSocioId(rutina.getSocioId());

        String entrenadorNombre = (String) entrenador.get("nombres") + " " + socio.get("apellidos") ;
        String socioNombre = (String) socio.get("nombres") + " " + socio.get("apellidos");
        return new RutinaResponseDTO(
                rutina.getId(),
                socioNombre,
                entrenadorNombre,
                rutina.getDescripcion()
        );

    }

    public void eliminar(Long id){
        rutinaRepository.deleteById(id);
    }

    public List<RutinaResponseDTO> buscarTodo(){
        return rutinaRepository.findAll().stream().map(this::mapToDTO).collect(Collectors.toList());
    }

    public Optional<RutinaResponseDTO> buscarPorId(Long id){
        return rutinaRepository.findById(id).map(this::mapToDTO);
    }

    public RutinaResponseDTO guardar(RutinaRequestDTO dto){
        Map<String, Object> entrenador = entrenadorClient.obtenerEntrenadorId(dto.getEntrenadorId());
        Map<String, Object> socio = socioClient.obtenerSocioId(dto.getSocioId());

        Rutina rutina = new Rutina(
                null,
                dto.getSocioId(),
                dto.getEntrenadorId(),
                dto.getDescripcion()

        );
        return mapToDTO(rutinaRepository.save(rutina));
    }

    public Optional<RutinaResponseDTO> actualizar(Long id, RutinaRequestDTO dto) {
        return rutinaRepository.findById(id).map(existente -> {
            Map<String, Object> entrenador = entrenadorClient.obtenerEntrenadorId(dto.getEntrenadorId());
            Map<String, Object> socio = socioClient.obtenerSocioId(dto.getSocioId());

            existente.setSocioId(dto.getSocioId());
            existente.setEntrenadorId(dto.getEntrenadorId());
            existente.setDescripcion(dto.getDescripcion());
            return mapToDTO(rutinaRepository.save(existente));
        });
    }

}
