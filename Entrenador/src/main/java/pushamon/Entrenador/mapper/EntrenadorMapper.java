package pushamon.Entrenador.mapper;

import org.springframework.stereotype.Component;
import pushamon.Entrenador.DTO.EntrenadorDTO;
import pushamon.Entrenador.model.Entrenador;

import java.util.List;

@Component
public class EntrenadorMapper {

    public EntrenadorDTO toDTO(Entrenador entrenador) {
        if (entrenador == null) return null;
        EntrenadorDTO dto = new EntrenadorDTO();
        dto.setNombre(entrenador.getNombre());
        dto.setEdad(entrenador.getEdad());
        dto.setCiudadOrigen(entrenador.getCiudadOrigen());
        dto.setNivelEntrenador(entrenador.getNivelEntrenador());
        return dto;
    }

    public List<EntrenadorDTO> toDTOList(List<Entrenador> listado) {
        return listado.stream()
                .map(this::toDTO)
                .toList();
    }
}