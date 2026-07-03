package Pushamon.Mision.mapper;


import Pushamon.Mision.DTO.MisionDTO;
import Pushamon.Mision.model.Mision;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class MisionMapper {

    public MisionDTO toDTO(Mision mision) {
        if (mision == null) return null;
        MisionDTO dto = new MisionDTO();
        dto.setNombre(mision.getNombre());
        dto.setCategoria(mision.getCategoria());
        dto.setDificultad(mision.getDificultad());
        dto.setRecompensa(mision.getRecompensa());
        dto.setEstado(mision.getCompletada() != null && mision.getCompletada() ? "COMPLETADA" : "PENDIENTE");
        return dto;
    }

    public List<MisionDTO> toDTOList(List<Mision> listado) {
        return listado.stream()
                .map(this::toDTO)
                .toList();
    }
}
