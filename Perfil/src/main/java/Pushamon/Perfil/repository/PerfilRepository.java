package Pushamon.Perfil.repository;


import Pushamon.Perfil.model.Perfil;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
@Repository
public interface PerfilRepository  extends JpaRepository<Perfil, Long>{

    List<Perfil> findByNombreContainingIgnoreCase(String nombre);

    @Query("SELECT p FROM Perfil p WHERE p.edad BETWEEN ?1 AND ?2")
    List<Perfil> findByRangoEdad(Integer min, Integer max);

    @Query("SELECT p FROM Perfil p WHERE p.cantPokemon >= ?1")
    List<Perfil> findByMinPokemon(Integer minPokemon);

    @Query("SELECT p FROM Perfil p WHERE p.nivelEntrenador >= ?1")
    List<Perfil> findByMinNivel(Integer minNivel);

    @Query("SELECT p FROM Perfil p WHERE p.nivelEntrenador BETWEEN ?1 AND ?2")
    List<Perfil> findByRangoNivel(Integer min, Integer max);

}
