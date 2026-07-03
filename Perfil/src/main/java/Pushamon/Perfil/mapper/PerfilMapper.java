package Pushamon.Perfil.mapper;


import Pushamon.Perfil.DTO.PerfilDTO;
import Pushamon.Perfil.model.Perfil;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class PerfilMapper {

    public PerfilDTO toDTO(Perfil perfil) {
        if (perfil == null) return null;
        PerfilDTO dto = new PerfilDTO();
        dto.setNombre(perfil.getNombre());
        dto.setEdad(perfil.getEdad());
        dto.setCantPokemon(perfil.getCantPokemon());
        dto.setNivelEntrenador(perfil.getNivelEntrenador());
        dto.setResumen(perfil.getBiografia() != null && perfil.getBiografia().length() > 50
                ? perfil.getBiografia().substring(0, 50) + "..."
                : perfil.getBiografia());
        return dto;
    }

    public List<PerfilDTO> toDTOList(List<Perfil> listado) {
        return listado.stream()
                .map(this::toDTO)
                .toList();
    }
}