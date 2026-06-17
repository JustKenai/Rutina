package cl.clase.RutinaTestMock;

import cl.rutina.dto.request.RutinaRequestDTO;
import cl.rutina.dto.response.RutinaResponseDTO;
import cl.rutina.model.Rutina;
import cl.rutina.repository.RutinaRepository;
import cl.rutina.service.RutinaService;
import cl.rutina.webclient.EntrenadorClient;
import cl.rutina.webclient.SocioClient;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)

public class RutinaServiceTest {

    @Mock
    private RutinaRepository rutinaRepository;

    @Mock
    private EntrenadorClient entrenadorClient;

    @Mock
    private SocioClient socioClient;

    @InjectMocks
    private RutinaService rutinaService;

    @Test
    void deberiaGuardarRutina() {
        RutinaRequestDTO dto = RutinaServiceMock.crearRutinaRequest(1L, 1L, "Rutina de fuerza");

        Map<String, Object> entrenador = Map.of("nombres", "Juan", "apellidos", "Pérez");
        Map<String, Object> socio = Map.of("nombres", "Carlos", "apellidos", "Ramírez");

        when(entrenadorClient.obtenerEntrenadorId(1L)).thenReturn(entrenador);
        when(socioClient.obtenerSocioId(1L)).thenReturn(socio);

        Rutina rutinaGuardada = RutinaServiceMock.crearRutina(1L, dto.getSocioId(), dto.getEntrenadorId(), dto.getDescripcion());
        when(rutinaRepository.save(any(Rutina.class))).thenReturn(rutinaGuardada);

        RutinaResponseDTO resultado = rutinaService.guardar(dto);

        assertEquals("Carlos Ramírez", resultado.getSocio());
        assertEquals("Juan Pérez", resultado.getEntrenador());
        assertEquals("Rutina de fuerza", resultado.getDescripcion());
        verify(rutinaRepository).save(any(Rutina.class));
    }

    @Test
    void deberiaActualizarRutina() {
        Rutina existente = RutinaServiceMock.crearRutina(1L, 1L, 1L, "Rutina antigua");
        RutinaRequestDTO dto = RutinaServiceMock.crearRutinaRequest(2L, 2L, "Rutina actualizada");

        Map<String, Object> entrenador = Map.of("nombres", "Ana", "apellidos", "Gómez");
        Map<String, Object> socio = Map.of("nombres", "Pedro", "apellidos", "López");

        when(rutinaRepository.findById(1L)).thenReturn(Optional.of(existente));
        when(entrenadorClient.obtenerEntrenadorId(2L)).thenReturn(entrenador);
        when(socioClient.obtenerSocioId(2L)).thenReturn(socio);
        when(rutinaRepository.save(any(Rutina.class))).thenReturn(existente);

        Optional<RutinaResponseDTO> resultado = rutinaService.actualizar(1L, dto);

        assertTrue(resultado.isPresent());
        assertEquals("Rutina actualizada", resultado.get().getDescripcion());
        assertEquals("Pedro López", resultado.get().getSocio());
        assertEquals("Ana Gómez", resultado.get().getEntrenador());
        verify(rutinaRepository).findById(1L);
        verify(rutinaRepository).save(any(Rutina.class));
    }

    @Test
    void deberiaEliminarRutina() {
        rutinaService.eliminar(1L);
        verify(rutinaRepository).deleteById(1L);
    }

    @Test
    void deberiaBuscarTodasLasRutinas() {
        Rutina r1 = RutinaServiceMock.crearRutina(1L, 1L, 1L, "Rutina cardio");
        Rutina r2 = RutinaServiceMock.crearRutina(2L, 2L, 2L, "Rutina pesas");

        Map<String, Object> entrenador = Map.of("nombres", "Luis", "apellidos", "Martínez");
        Map<String, Object> socio = Map.of("nombres", "Pedro", "apellidos", "López");

        when(rutinaRepository.findAll()).thenReturn(List.of(r1, r2));
        when(entrenadorClient.obtenerEntrenadorId(any(Long.class))).thenReturn(entrenador);
        when(socioClient.obtenerSocioId(any(Long.class))).thenReturn(socio);

        List<RutinaResponseDTO> resultado = rutinaService.buscarTodo();

        assertEquals(2, resultado.size());
        assertEquals("Rutina cardio", resultado.get(0).getDescripcion());
        verify(rutinaRepository).findAll();
    }

    @Test
    void deberiaBuscarRutinaPorId() {
        Rutina rutina = RutinaServiceMock.crearRutina(1L, 1L, 1L, "Rutina HIIT");

        Map<String, Object> entrenador = Map.of("nombres", "Carlos", "apellidos", "Ramírez");
        Map<String, Object> socio = Map.of("nombres", "José", "apellidos", "Fernández");

        when(rutinaRepository.findById(1L)).thenReturn(Optional.of(rutina));
        when(entrenadorClient.obtenerEntrenadorId(1L)).thenReturn(entrenador);
        when(socioClient.obtenerSocioId(1L)).thenReturn(socio);

        Optional<RutinaResponseDTO> resultado = rutinaService.buscarPorId(1L);

        assertTrue(resultado.isPresent());
        assertEquals("Rutina HIIT", resultado.get().getDescripcion());
        assertEquals("José Fernández", resultado.get().getSocio());
        assertEquals("Carlos Ramírez", resultado.get().getEntrenador());
        verify(rutinaRepository).findById(1L);
    }

}
