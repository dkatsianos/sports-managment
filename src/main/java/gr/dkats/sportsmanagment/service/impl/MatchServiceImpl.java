package gr.dkats.sportsmanagment.service.impl;

import gr.dkats.sportsmanagment.model.enums.Sport;
import gr.dkats.sportsmanagment.model.persistance.Match;
import gr.dkats.sportsmanagment.repository.MatchRepository;
import gr.dkats.sportsmanagment.service.MatchOddsService;
import gr.dkats.sportsmanagment.service.MatchService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
@Transactional
public class MatchServiceImpl implements MatchService {

    private final MatchRepository repo;
    private final MatchOddsService matchOddsService;

    public MatchServiceImpl(MatchRepository repo, MatchOddsService matchOddsService) {
        this.repo = repo;
        this.matchOddsService = matchOddsService;
    }

    @Override
    @Transactional(readOnly = true)
    public List<Match> getAll() {
        return repo.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Match getById(Long id) {
        return repo.findById(id).orElseThrow(() -> new IllegalArgumentException("Η εγγραφή με  " + id + " δεν βρέθηκε"));
    }

    @Override
    public Match create(Match match) {
        match.setId(null);
        if (match.getTeamA().equals(match.getTeamB())) {
            throw new IllegalArgumentException("Η Ομάδα A και η Ομάδα B δεν μπορούν να είναι ίδιες.");
        }
        return repo.save(match);
    }

    @Override
    @Transactional
    public Match update(Long id, Match match) {
        Match existing = getById(id);
        if (existing == null) {
            throw new IllegalArgumentException("Η εγγραφή με  " + id + " δεν βρέθηκε");
        }

        if (match.getTeamA().equals(match.getTeamB())) {
            throw new IllegalArgumentException("Η Ομάδα A και η Ομάδα B δεν μπορούν να είναι ίδιες.");
        }

        existing.setDescription(match.getDescription());
        existing.setMatchDate(match.getMatchDate());
        existing.setMatchTime(match.getMatchTime());
        existing.setTeamA(match.getTeamA());
        existing.setTeamB(match.getTeamB());
        existing.setSport(match.getSport());
        existing.getOdds().clear();
        existing.setOdds(match.getOdds());

        return repo.saveAndFlush(existing);
    }


    @Override
    public void delete(Long id) {
        if (!repo.existsById(id)) throw new IllegalArgumentException("Η εγγραφή με  " + id + " δεν βρέθηκε");
        repo.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Match> findBySport(Sport sport) {
        return repo.findBySport(sport);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Match> findByMatchDate(LocalDate date) {
        return repo.findByMatchDate(date);
    }
}

