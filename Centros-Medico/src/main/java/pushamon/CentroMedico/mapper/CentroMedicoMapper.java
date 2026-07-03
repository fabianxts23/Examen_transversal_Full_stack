package pushamon.CentroMedico.mapper;

import org.springframework.stereotype.Component;
import pushamon.CentroMedico.DTO.CentroMedicoPokemonDTO;
import pushamon.CentroMedico.model.CentroMedicoPokemon;

import java.util.List;

@Component
public class CentroMedicoMapper {

    public CentroMedicoPokemonDTO toDTO(CentroMedicoPokemon centro) {
        if (centro == null) return null;
        CentroMedicoPokemonDTO dto = new CentroMedicoPokemonDTO();
        dto.setNombre(centro.getNombre());
        dto.setCiudad(centro.getCiudad());
        dto.setNombre(centro.getNombreEnfermera());
        dto.setCapacidadCamas(centro.getCapacidadCamas());
        dto.setCostoFormateado(centro.getCostoCuracionBasica() + " Pokédolares");
        return dto;
    }

    public List<CentroMedicoPokemonDTO> toDTOList(List<CentroMedicoPokemon> listado) {
        return listado.stream()
                .map(this::toDTO)
                .toList();
    }
}