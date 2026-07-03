package pushamon.Region.service;

import pushamon.Region.DTO.RegionDTO;
import pushamon.Region.model.Region;
import pushamon.Region.repository.RegionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class RegionService {

    // Única dependencia real y necesaria para la persistencia
    private final RegionRepository repository;

    // CRUD Basico
    public List<Region> obtenerTodos() {
        return repository.findAll();
    }

    public Region obtenerPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Region no encontrada con id: " + id));
    }

    public Region crear(Region region) {
        return repository.save(region);
    }

    public Region actualizar(Long id, Region regionActualizada) {
        Region existente = obtenerPorId(id);
        existente.setNombre(regionActualizada.getNombre());
        existente.setClimaPredominante(regionActualizada.getClimaPredominante());
        existente.setGeneracion(regionActualizada.getGeneracion());
        existente.setNumeroCiudades(regionActualizada.getNumeroCiudades());
        existente.setNumeroGimnasios(regionActualizada.getNumeroGimnasios());
        return repository.save(existente);
    }

    public void eliminar(Long id) {
        Region existente = obtenerPorId(id);
        repository.delete(existente);
    }

    // REPORTES ESPECIALIZADOS
    public List<?> obtenerPorGeneracion(Integer generacion) {
        return repository.findByGeneracion(generacion);
    }

    public List<?> obtenerPorClima(String clima) {
        return repository.findByClimaPredominante(clima);
    }

    public List<?> obtenerPorMinGimnasios(Integer min) {
        return repository.findByMinGimnasios(min);
    }

    public List<?> obtenerPorRangoCiudades(Integer min, Integer max) {
        return repository.findByRangoCiudades(min, max);
    }

    public List<?> obtenerPorRangoGeneracion(Integer min, Integer max) {
        return repository.findByRangoGeneracion(min, max);
    }

    // DTO
    public List<RegionDTO> obtenerListadoDTO() {
        return repository.findAll().stream()
                .map(r -> new RegionDTO(
                        r.getNombre(),
                        r.getClimaPredominante(),
                        r.getGeneracion(),
                        r.getNumeroCiudades(),
                        r.getNumeroGimnasios()
                ))
                .collect(Collectors.toList());
    }
}