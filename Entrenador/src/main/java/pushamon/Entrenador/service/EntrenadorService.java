package pushamon.Entrenador.service;

import pushamon.Entrenador.DTO.EntrenadorDTO;
import pushamon.Entrenador.model.Entrenador;
import pushamon.Entrenador.repository.EntrenadorRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class EntrenadorService {

    private final EntrenadorRepository repository;

    // CRUD
    public List<Entrenador> obtenerTodos() {
        return repository.findAll();
    }

    public Entrenador obtenerPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Entrenador no encontrado con id: " + id));
    }

    public Entrenador crear(Entrenador entrenador) {
        return repository.save(entrenador);
    }

    public Entrenador actualizar(Long id, Entrenador entrenadorActualizado) {
        Entrenador existente = obtenerPorId(id);
        existente.setNombre(entrenadorActualizado.getNombre());
        existente.setEmail(entrenadorActualizado.getEmail());
        existente.setEdad(entrenadorActualizado.getEdad());
        existente.setCiudadOrigen(entrenadorActualizado.getCiudadOrigen());
        existente.setNivelEntrenador(entrenadorActualizado.getNivelEntrenador());
        return repository.save(existente);
    }

    public void eliminar(Long id) {
        repository.deleteById(id);
    }

    // REPORTES ESPECIALIZADOS
    public List<Entrenador> obtenerPorCiudad(String ciudad) {
        return repository.findByCiudadOrigen(ciudad);
    }

    public List<Entrenador> obtenerPorMinNivel(Integer min) {
        return repository.findByNivelEntrenadorGreaterThanEqual(min);
    }

    public List<Entrenador> obtenerPorRangoEdad(Integer min, Integer max) {
        return repository.findByEdadBetween(min, max);
    }

    public List<Entrenador> obtenerPorRangoNivel(Integer min, Integer max) {
        return repository.findByNivelEntrenadorBetween(min, max);
    }

    // DTO
    public List<EntrenadorDTO> obtenerListadoDTO() {
        return repository.findAll().stream()
                .map(e -> new EntrenadorDTO(
                        e.getNombre(),
                        e.getEdad(),
                        e.getCiudadOrigen(),
                        e.getNivelEntrenador()
                ))
                .collect(Collectors.toList());
    }
}