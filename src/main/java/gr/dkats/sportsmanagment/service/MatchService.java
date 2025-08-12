package gr.dkats.sportsmanagment.service;

import gr.dkats.sportsmanagment.model.enums.Sport;
import gr.dkats.sportsmanagment.model.persistance.Match;

import java.time.LocalDate;
import java.util.List;

public interface MatchService {
    List<Match> getAll();

    Match getById(Long id);

    Match create(Match match);

    Match update(Long id, Match match);

    void delete(Long id);

    List<Match> findBySport(Sport sport);

    List<Match> findByMatchDate(LocalDate date);
}