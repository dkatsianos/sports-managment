package gr.dkats.sportsmanagment.model.mapper;

import gr.dkats.sportsmanagment.model.dto.MatchDTO;
import gr.dkats.sportsmanagment.model.persistance.Match;
import org.mapstruct.AfterMapping;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface MatchMapper {

    MatchDTO toDto(Match match);

    Match toEntity(MatchDTO dto);

    @AfterMapping
    default void link(@MappingTarget Match m) {
        if (m.getOdds() != null) m.getOdds().forEach(o -> o.setMatch(m));
    }

}