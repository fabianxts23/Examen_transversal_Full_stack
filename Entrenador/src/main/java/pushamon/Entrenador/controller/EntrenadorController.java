package pushamon.Entrenador.controller;

import pushamon.Entrenador.DTO.EntrenadorDTO;
import pushamon.Entrenador.model.Entrenador;
import pushamon.Entrenador.service.EntrenadorService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/entrenador")
@RequiredArgsConstructor
public class EntrenadorController {

    private final EntrenadorService service;

    @GetMapping
    public List<Entrenador> obtenerTodos() {
        return service.obtenerTodos();
    }

    @GetMapping("/{id}")
    public Entrenador obtenerPorId(@PathVariable Long id) {
        return service.obtenerPorId(id);
    }

    @PostMapping
    public Entrenador crear(@RequestBody Entrenador entrenador) {
        return service.crear(entrenador);
    }

    @PutMapping("/{id}")
    public Entrenador actualizar(@PathVariable Long id, @RequestBody Entrenador entrenador) {
        return service.actualizar(id, entrenador);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {
        service.eliminar(id);
    }

    @GetMapping("/ciudad/{ciudad}")
    public List<Entrenador> porCiudad(@PathVariable String ciudad) {
        return service.obtenerPorCiudad(ciudad);
    }

    @GetMapping("/dto")
    public List<EntrenadorDTO> obtenerDTO() {
        return service.obtenerListadoDTO();
    }
}