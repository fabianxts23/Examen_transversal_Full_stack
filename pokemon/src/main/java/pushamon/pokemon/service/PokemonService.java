package pushamon.pokemon.service;

import pushamon.pokemon.DTO.PokemonDTO;
import pushamon.pokemon.model.Pokemon;
import pushamon.pokemon.repository.PokemonRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class PokemonService {

    private final PokemonRepository repository;

    // CRUD
    public List<Pokemon> obtenerTodos() {
        return repository.findAll();
    }

    public Pokemon obtenerPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Pokemon no encontrado"));
    }

    public Pokemon crear(Pokemon pokemon) {
        return repository.save(pokemon);
    }

    public Pokemon actualizar(Long id, Pokemon pokemonActualizado) {
        Pokemon existente = obtenerPorId(id);
        existente.setNombre(pokemonActualizado.getNombre());
        existente.setTipo(pokemonActualizado.getTipo());
        existente.setTipoSecundario(pokemonActualizado.getTipoSecundario());
        existente.setNivel(pokemonActualizado.getNivel());
        existente.setPuntosSalud(pokemonActualizado.getPuntosSalud());
        return repository.save(existente);
    }

    public void eliminar(Long id) {
        repository.deleteById(id);
    }

    // REPORTES
    public List<Pokemon> obtenerPorTipo(String tipo) {
        return repository.findByTipo(tipo);
    }

    public List<Pokemon> obtenerPorTipos(String tipo, String tipoSecundario) {
        return repository.findByTipoAndTipoSecundario(tipo, tipoSecundario);
    }

    public List<Pokemon> obtenerPorNivelMinimo(Integer nivel) {
        return repository.findByNivelGreaterThanEqual(nivel);
    }

    public List<Pokemon> obtenerPorRangoSalud(Integer min, Integer max) {
        return repository.findByRangoSalud(min, max);
    }

    public List<Pokemon> obtenerConDobleTipo() {
        return repository.findConDobleTipo();
    }

    // DTO
    public List<PokemonDTO> obtenerListadoDTO() {
        return repository.findAll().stream()
                .map(p -> new PokemonDTO(
                        p.getNombre(),
                        p.getTipo(),
                        p.getTipoSecundario(),
                        p.getNivel(),
                        p.getPuntosSalud()
                ))
                .collect(Collectors.toList());
    }
}