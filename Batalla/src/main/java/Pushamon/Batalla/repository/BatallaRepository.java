package Pushamon.Batalla.repository;

import Pushamon.Batalla.model.Batalla;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
@Repository
public interface BatallaRepository extends JpaRepository<Batalla, Long> {

    List<Batalla> findByLugar(String lugar);

    List<Batalla> findByEntrenadorRetadorId(String entrenadorRetadorId);

    List<Batalla> findByEntrenadorRetadoId(String entrenadorRetadoId);

    List<Batalla> findByResultado(String resultado);

    @Query("SELECT b FROM Batalla b WHERE b.fechaBatalla BETWEEN ?1 AND ?2")
    List<Batalla> findByRangoFecha(LocalDate fechaInicio, LocalDate fechaFin);

    @Query("SELECT b FROM Batalla b WHERE b.entrenadorRetadorId = ?1 AND b.resultado = ?2")
    List<Batalla> findByRetadorYResultado(String entrenadorRetadorId, String resultado);

    @Query("SELECT b FROM Batalla b WHERE b.entrenadorRetadorId = ?1 AND b.resultado = ?2")
    List<Batalla> findByEntrenadorRetador(String entrenadorRetador);




}
