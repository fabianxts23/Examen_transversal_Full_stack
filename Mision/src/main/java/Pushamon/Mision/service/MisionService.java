package Pushamon.Mision.service;

import Pushamon.Mision.DTO.MisionDTO;
import Pushamon.Mision.model.Mision;
import Pushamon.Mision.repository.MisionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class MisionService {

    private final MisionRepository repository;

    // CRUD Basico
    public List<Mision> obtenerTodos() {
        return repository.findAll();
    }

    public Mision obtenerPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Mision no encontrada con id: " + id));
    }

    public Mision crear(Mision mision) {
        return repository.save(mision);
    }

    public Mision actualizar(Long id, Mision misionActualizada) {
        Mision existente = obtenerPorId(id);
        existente.setNombre(misionActualizada.getNombre());
        existente.setCategoria(misionActualizada.getCategoria());
        existente.setDificultad(misionActualizada.getDificultad());
        existente.setRecompensa(misionActualizada.getRecompensa());
        existente.setDescripcion(misionActualizada.getDescripcion());
        existente.setCompletada(misionActualizada.getCompletada());
        return repository.save(existente);
    }

    public void eliminar(Long id) {
        Mision existente = obtenerPorId(id);
        repository.delete(existente);
    }

    // REPORTES ESPECIALIZADOS
    public List<Mision> obtenerPorCategoria(String categoria) {
        return repository.findByCategoria(categoria);
    }

    public List<Mision> obtenerCompletadas() {
        return repository.findByCompletadaTrue();
    }

    public List<Mision> obtenerPendientes() {
        return repository.findByCompletadaFalse();
    }

    public List<Mision> obtenerPorMinDificultad(Integer min) {
        return repository.findByMinDificultad(min);
    }

    public List<Mision> obtenerPorRangoDificultad(Integer min, Integer max) {
        return repository.findByRangoDificultad(min, max);
    }

    public List<Mision> obtenerPorRecompensa(String texto) {
        return repository.findByRecompensaContiene(texto);
    }

    // DTO
    public List<MisionDTO> obtenerListadoDTO() {
        return repository.findAll().stream()
                .map(m -> new MisionDTO(
                        m.getNombre(),
                        m.getCategoria(),
                        m.getDificultad(),
                        m.getRecompensa(),
                        m.getCompletada()
                ))
                .collect(Collectors.toList());
    }
}