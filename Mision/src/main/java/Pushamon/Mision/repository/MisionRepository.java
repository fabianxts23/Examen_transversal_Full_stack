package Pushamon.Mision.repository;
import Pushamon.Mision.model.Mision;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MisionRepository extends JpaRepository<Mision, Long>{
    List<Mision> findByCategoria(String categoria);

    List<Mision> findByCompletadaTrue();

    List<Mision> findByCompletadaFalse();

    @Query("SELECT m FROM Mision m WHERE m.dificultad >= ?1")
    List<Mision> findByMinDificultad(Integer minDificultad);

    @Query("SELECT m FROM Mision m WHERE m.dificultad BETWEEN ?1 AND ?2")
    List<Mision> findByRangoDificultad(Integer min, Integer max);

    @Query("SELECT m FROM Mision m WHERE m.recompensa LIKE %?1%")
    List<Mision> findByRecompensaContiene(String texto);
}
