package cl.rutina.controller;

import cl.rutina.dto.request.RutinaRequestDTO;
import cl.rutina.dto.response.RutinaResponseDTO;
import cl.rutina.service.RutinaService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/rutina")
@RequiredArgsConstructor
@Tag(name = "Rutinas", description = "Operaciones relacionadas con las rutinas")
public class RutinaController {

    @Autowired
    private final RutinaService rutinaService;


    @GetMapping("/{id}")
    @Operation(summary = "Buscar por id las rutinas", description = "Obtiene rutina por Id")
    public ResponseEntity<?> buscar(@PathVariable Long id){
        return ResponseEntity.ok(rutinaService.buscarPorId(id));
    }

    @GetMapping
    @Operation(summary = "Buscar todas las rutinas", description = "Obtiene una lista de todas las rutinas")
    public ResponseEntity<?> buscarTodo(){
        return ResponseEntity.ok(rutinaService.buscarTodo());
    }

    @PostMapping
    @Operation(summary = "Agregar una rutina", description = "Obtiene agregar rutinas")
    public ResponseEntity<?> agregar(@Valid @RequestBody RutinaRequestDTO dto) {
        return ResponseEntity.status(201).body(rutinaService.guardar(dto));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Elimina rutinas", description = "Obtiene eliminar rutinas por Id")
    public ResponseEntity<Void> eliminar(@PathVariable Long id){
        if (rutinaService.buscarPorId(id).isEmpty()){
            return ResponseEntity.notFound().build();
        }
        rutinaService.eliminar(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{id}")
    @Operation(summary = "Actualiza rutinas", description = "Obtiene actualizar rutinas")
    public ResponseEntity<RutinaResponseDTO> actualizar(@PathVariable Long id, @Valid @RequestBody RutinaRequestDTO dto) {
        return rutinaService.actualizar(id, dto)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

}
