package Pushamon.Batalla.mapper;


import Pushamon.Batalla.DTO.BatallaDTO;
import Pushamon.Batalla.model.Batalla;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class BatallaMapper {

    public BatallaDTO toDTO(Batalla batalla) {
        if (batalla == null) return null;
        BatallaDTO dto = new BatallaDTO();
        dto.setFechaBatalla(batalla.getFechaBatalla());
        dto.setLugar(batalla.getLugar());
        dto.setEnfrentamiento(batalla.getEntrenadorRetadorId() + " VS " + batalla.getEntrenadorRetadoId());
        dto.setResultado(batalla.getResultado());
        return dto;
    }

    public List<BatallaDTO> toDTOList(List<Batalla> listado) {
        return listado.stream()
                .map(this::toDTO)
                .toList();
    }
}