package pushamon.CentroMedico.service;

import pushamon.CentroMedico.model.CentroMedicoPokemon;
import pushamon.CentroMedico.repository.CentroMedicoPokemonRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CentroMedicoPokemonService {

    private final CentroMedicoPokemonRepository repository;

    // ========== CRUD BÁSICO ==========

    @Transactional(readOnly = true)
    public List<CentroMedicoPokemon> obtenerTodos() {
        return repository.findAll();
    }

    @Transactional(readOnly = true)
    public CentroMedicoPokemon obtenerPorId(Long id) {
        if (id == null) {
            throw new IllegalArgumentException("El ID no puede ser nulo");
        }
        return repository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(
                        "Centro Médico no encontrado con id: " + id));
    }

    @Transactional
    public CentroMedicoPokemon crear(CentroMedicoPokemon centro) {
        validarCentroMedico(centro);
        return repository.save(centro);
    }

    @Transactional
    public CentroMedicoPokemon actualizar(Long id, CentroMedicoPokemon centroActualizado) {
        validarCentroMedicoParcial(centroActualizado);
        CentroMedicoPokemon existente = obtenerPorId(id);

        if (centroActualizado.getNombre() != null) {
            existente.setNombre(centroActualizado.getNombre());
        }
        if (centroActualizado.getCiudad() != null) {
            existente.setCiudad(centroActualizado.getCiudad());
        }
        if (centroActualizado.getNombreEnfermera() != null) {
            existente.setNombreEnfermera(centroActualizado.getNombreEnfermera());
        }
        if (centroActualizado.getCapacidadCamas() != null) {
            existente.setCapacidadCamas(centroActualizado.getCapacidadCamas());
        }
        if (centroActualizado.getCostoCuracionBasica() != null) {
            existente.setCostoCuracionBasica(centroActualizado.getCostoCuracionBasica());
        }

        return repository.save(existente);
    }

    @Transactional
    public void eliminar(Long id) {
        CentroMedicoPokemon existente = obtenerPorId(id);
        repository.delete(existente);
    }

    // ========== REPORTES ESPECIALIZADOS ==========

    @Transactional(readOnly = true)
    public List<CentroMedicoPokemon> obtenerPorCiudad(String ciudad) {
        if (ciudad == null || ciudad.trim().isEmpty()) {
            throw new IllegalArgumentException("La ciudad no puede estar vacía");
        }
        return repository.findByCiudad(ciudad);
    }

    @Transactional(readOnly = true)
    public List<CentroMedicoPokemon> obtenerPorEnfermera(String nombreEnfermera) {
        if (nombreEnfermera == null || nombreEnfermera.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre de la enfermera no puede estar vacío");
        }
        return repository.findByNombreEnfermera(nombreEnfermera);
    }

    @Transactional(readOnly = true)
    public List<CentroMedicoPokemon> obtenerPorMinCapacidad(Integer min) {
        if (min == null || min < 0) {
            throw new IllegalArgumentException("La capacidad mínima debe ser >= 0");
        }
        return repository.findByMinCapacidad(min);
    }

    @Transactional(readOnly = true)
    public List<CentroMedicoPokemon> obtenerPorMaxCosto(Integer max) {
        if (max == null || max < 0) {
            throw new IllegalArgumentException("El costo máximo debe ser >= 0");
        }
        return repository.findByMaxCosto(max);
    }

    @Transactional(readOnly = true)
    public List<CentroMedicoPokemon> obtenerPorRangoCosto(Integer min, Integer max) {
        if (min == null || max == null || min < 0 || max < 0) {
            throw new IllegalArgumentException("Los costos deben ser >= 0");
        }
        if (min > max) {
            throw new IllegalArgumentException("El costo mínimo no puede ser mayor que el máximo");
        }
        return repository.findByRangoCosto(min, max);
    }

    // ========== VALIDACIONES ==========

    private void validarCentroMedico(CentroMedicoPokemon centro) {
        if (centro == null) {
            throw new IllegalArgumentException("El centro médico no puede ser nulo");
        }
        if (centro.getNombre() == null || centro.getNombre().trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre es obligatorio");
        }
        if (centro.getCiudad() == null || centro.getCiudad().trim().isEmpty()) {
            throw new IllegalArgumentException("La ciudad es obligatoria");
        }
        if (centro.getNombreEnfermera() == null || centro.getNombreEnfermera().trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre de la enfermera es obligatorio");
        }
        if (centro.getCapacidadCamas() == null || centro.getCapacidadCamas() < 0) {
            throw new IllegalArgumentException("La capacidad de camas debe ser >= 0");
        }
        if (centro.getCostoCuracionBasica() == null || centro.getCostoCuracionBasica() < 0) {
            throw new IllegalArgumentException("El costo debe ser >= 0");
        }
    }

    private void validarCentroMedicoParcial(CentroMedicoPokemon centro) {
        if (centro == null) {
            throw new IllegalArgumentException("El centro médico no puede ser nulo");
        }
        if (centro.getNombre() != null && centro.getNombre().trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre no puede estar vacío");
        }
        if (centro.getCiudad() != null && centro.getCiudad().trim().isEmpty()) {
            throw new IllegalArgumentException("La ciudad no puede estar vacía");
        }
        if (centro.getNombreEnfermera() != null && centro.getNombreEnfermera().trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre de la enfermera no puede estar vacío");
        }
        if (centro.getCapacidadCamas() != null && centro.getCapacidadCamas() < 0) {
            throw new IllegalArgumentException("La capacidad de camas debe ser >= 0");
        }
        if (centro.getCostoCuracionBasica() != null && centro.getCostoCuracionBasica() < 0) {
            throw new IllegalArgumentException("El costo debe ser >= 0");
        }
    }
}