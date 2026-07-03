package pushamon.Entrenador.controller;

import pushamon.Entrenador.model.EntrenadorPokemon;
import pushamon.Entrenador.service.EntrenadorPokemonService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/entrenadores")
@RequiredArgsConstructor
public class EntrenadorPokemonController {

    private final EntrenadorPokemonService service;

    @GetMapping
    public List<EntrenadorPokemon> obtenerTodos() {
        return service.obtenerTodos();
    }

    @PostMapping
    public EntrenadorPokemon crear(@RequestBody EntrenadorPokemon relacion) {
        return service.crear(relacion);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {
        service.eliminar(id);
    }
}