package gr.dkats.sportsmanagment.repository;


import gr.dkats.sportsmanagment.model.persistance.MatchOdds;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface MatchOddsRepository extends JpaRepository<MatchOdds, Long> {
    List<MatchOdds> findByMatchId(Long matchId);
}