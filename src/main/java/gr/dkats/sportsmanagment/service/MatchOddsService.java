package gr.dkats.sportsmanagment.service;

import gr.dkats.sportsmanagment.model.persistance.MatchOdds;

import java.util.List;

public interface MatchOddsService {

    MatchOdds getById(Long id);

    MatchOdds create(Long matchId, MatchOdds odds);

    MatchOdds update(Long id, MatchOdds odds);

    void delete(Long id);

    List<MatchOdds> findByMatchId(Long matchId);
}