package Pushamon.Perfil.service;

import Pushamon.Perfil.DTO.PerfilDTO;
import Pushamon.Perfil.model.Perfil;
import Pushamon.Perfil.repository.PerfilRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class PerfilService {

    private final PerfilRepository repository;

    // CRUD Basico
    public List<?> obtenerTodos() {
        return repository.findAll();
    }

    public Perfil obtenerPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Perfil no encontrado con id: " + id));
    }

    public Perfil crear(Perfil perfil) {
        return repository.save(perfil);
    }

    public Perfil actualizar(Long id, Perfil perfilActualizado) {
        Perfil existente = obtenerPorId(id);
        existente.setNombre(perfilActualizado.getNombre());
        existente.setEdad(perfilActualizado.getEdad());
        existente.setCantPokemon(perfilActualizado.getCantPokemon());
        existente.setNivelEntrenador(perfilActualizado.getNivelEntrenador());
        existente.setBiografia(perfilActualizado.getBiografia());
        return repository.save(existente);
    }

    public void eliminar(Long id) {
        Perfil existente = obtenerPorId(id);
        repository.delete(existente);
    }

    // REPORTES ESPECIALIZADOS
    public List<?> obtenerPorNombre(String nombre) {
        return repository.findByNombreContainingIgnoreCase(nombre);
    }

    public List<?> obtenerPorRangoEdad(Integer min, Integer max) {
        return repository.findByRangoEdad(min, max);
    }

    public List<?> obtenerPorMinPokemon(Integer min) {
        return repository.findByMinPokemon(min);
    }

    public List<?> obtenerPorMinNivel(Integer min) {
        return repository.findByMinNivel(min);
    }

    public List<?> obtenerPorRangoNivel(Integer min, Integer max) {
        return repository.findByRangoNivel(min, max);
    }

    // DTO
    public List<PerfilDTO> obtenerListadoDTO() {
        return repository.findAll().stream()
                .map(p -> new PerfilDTO(
                        p.getNombre(),
                        p.getEdad(),
                        p.getCantPokemon(),
                        p.getNivelEntrenador(),
                        p.getBiografia()
                ))
                .collect(Collectors.toList());
    }
}
