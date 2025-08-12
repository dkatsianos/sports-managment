package gr.dkats.sportsmanagment.model.mapper;

import gr.dkats.sportsmanagment.model.dto.MatchOddsDTO;
import gr.dkats.sportsmanagment.model.persistance.MatchOdds;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface MatchOddsMapper {

    MatchOddsDTO toDto(MatchOdds matchOdds);

    MatchOdds toEntity(MatchOddsDTO dto);
}