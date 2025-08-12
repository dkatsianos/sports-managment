package gr.dkats.sportsmanagment.service.impl;


import gr.dkats.sportsmanagment.model.persistance.Match;
import gr.dkats.sportsmanagment.model.persistance.MatchOdds;
import gr.dkats.sportsmanagment.repository.MatchOddsRepository;
import gr.dkats.sportsmanagment.repository.MatchRepository;
import gr.dkats.sportsmanagment.service.MatchOddsService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class MatchOddsServiceImpl implements MatchOddsService {

    private final MatchOddsRepository oddsRepo;
    private final MatchRepository matchRepo;

    public MatchOddsServiceImpl(MatchOddsRepository oddsRepo, MatchRepository matchRepo) {
        this.oddsRepo = oddsRepo;
        this.matchRepo = matchRepo;
    }

    @Override
    @Transactional(readOnly = true)
    public MatchOdds getById(Long id) {
        if (!oddsRepo.existsById(id)) throw new IllegalArgumentException("Η εγγραφή με  " + id + " δεν βρέθηκε");

        return oddsRepo.findById(id).orElseThrow(() -> new IllegalArgumentException("Η εγγραφή με  " + id + " δεν βρέθηκε"));
    }

    @Override
    public MatchOdds create(Long matchId, MatchOdds odds) {
        Match match = matchRepo.findById(matchId)
                .orElseThrow(() -> new IllegalArgumentException("Match " + matchId + " not found"));
        odds.setId(null);
        odds.setMatch(match);
        return oddsRepo.save(odds);
    }

    @Override
    public MatchOdds update(Long id, MatchOdds odds) {
        MatchOdds existing = getById(id);
        existing.setSpecifier(odds.getSpecifier());
        existing.setOdd(odds.getOdd());
        return oddsRepo.save(existing);
    }

    @Override
    public void delete(Long id) {
        if (!oddsRepo.existsById(id)) throw new IllegalArgumentException("Η εγγραφή με  " + id + " δεν βρέθηκε");
        oddsRepo.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<MatchOdds> findByMatchId(Long matchId) {
        return oddsRepo.findByMatchId(matchId);
    }
}