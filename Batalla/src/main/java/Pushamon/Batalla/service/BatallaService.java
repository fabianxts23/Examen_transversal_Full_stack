package Pushamon.Batalla.service;

import Pushamon.Batalla.DTO.BatallaDTO;
import Pushamon.Batalla.model.Batalla;
import Pushamon.Batalla.repository.BatallaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

import static org.springframework.data.jpa.domain.AbstractPersistable_.id;

@Service
@RequiredArgsConstructor
public class BatallaService {

    private final BatallaRepository repository;

    // CRUD Basico
    public List<?> obtenerTodos() {
        return repository.findAll();
    }

    public Batalla obtenerPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Batalla no encontrada con id: " + id));
    }

    public Batalla crear(Batalla batalla) {
        return repository.save(batalla);
    }

    public Batalla actualizar(Long id, Batalla batallaActualizada) {
        Batalla existente = obtenerPorId(id);
        existente.setFechaBatalla(batallaActualizada.getFechaBatalla());
        existente.setLugar(batallaActualizada.getLugar());
        existente.setEntrenadorRetadorId(batallaActualizada.getEntrenadorRetadorId());
        existente.setEntrenadorRetadoId(batallaActualizada.getEntrenadorRetadoId());
        existente.setResultado(batallaActualizada.getResultado());
        return repository.save(existente);
    }

    public void eliminar(Long id) {
        Batalla existente = obtenerPorId(id);
        repository.delete(existente);
    }

    // REPORTES ESPECIALIZADOS
    public List<Batalla> obtenerPorLugar(String lugar) {
        return repository.findByLugar(lugar);
    }

    public List<Batalla> obtenerPorRetador(String retador) {
        return repository.findByEntrenadorRetador(retador);
    }

    public List<Batalla> obtenerPorRetado(String retado) {
        return repository.findByEntrenadorRetadoId(retado);
    }

    public List<Batalla> obtenerPorResultado(String resultado) {
        return repository.findByResultado(resultado);
    }

    public List<Batalla> obtenerPorRangoFecha(LocalDate inicio, LocalDate fin) {
        return repository.findByRangoFecha(inicio, fin);
    }

    public List<Batalla> obtenerPorRetadorYResultado(String retador, String resultado) {
        return repository.findByRetadorYResultado(retador, resultado);
    }

    // DTO
    public List<BatallaDTO> obtenerListadoDTO() {
        return repository.findAll().stream()
                .map(b -> new BatallaDTO(
                        b.getFechaBatalla(),
                        b.getLugar(),
                        b.getEntrenadorRetadorId(),
                        b.getEntrenadorRetadoId(),
                        b.getResultado()
                ))
                .collect(Collectors.toList());
    }
}
