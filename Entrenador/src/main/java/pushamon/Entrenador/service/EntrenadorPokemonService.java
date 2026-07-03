package pushamon.Entrenador.service;

import pushamon.Entrenador.model.EntrenadorPokemon;
import pushamon.Entrenador.repository.EntrenadorPokemonRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EntrenadorPokemonService {

    private final EntrenadorPokemonRepository repository;

    public List<EntrenadorPokemon> obtenerTodos() {
        return repository.findAll();
    }

    public EntrenadorPokemon obtenerPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Relación no encontrada con id: " + id));
    }

    public EntrenadorPokemon crear(EntrenadorPokemon relacion) {
        return repository.save(relacion);
    }

    public void eliminar(Long id) {
        repository.deleteById(id);
    }
}