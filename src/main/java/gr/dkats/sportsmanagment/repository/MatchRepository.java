package gr.dkats.sportsmanagment.repository;


import gr.dkats.sportsmanagment.model.enums.Sport;
import gr.dkats.sportsmanagment.model.persistance.Match;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface MatchRepository extends JpaRepository<Match, Long> {
    // Προαιρετικά custom queries
    List<Match> findBySport(Sport sport);

    List<Match> findByMatchDate(LocalDate matchDate);
}
