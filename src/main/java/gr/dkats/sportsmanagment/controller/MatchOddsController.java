package gr.dkats.sportsmanagment.controller;

import gr.dkats.sportsmanagment.model.persistance.MatchOdds;
import gr.dkats.sportsmanagment.service.MatchOddsService;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping
public class MatchOddsController {

    private final MatchOddsService service;

    public MatchOddsController(MatchOddsService service) {
        this.service = service;
    }


    @Operation(summary = "Αναζήτηση odds για συγκεκριμένο match")
    @GetMapping("/matches/{matchId}/odds")
    public List<MatchOdds> getByMatch(@PathVariable Long matchId) {
        return service.findByMatchId(matchId);
    }

    @Operation(summary = "Αναζήτηση odds με ID")
    @GetMapping("/odds/{id}")
    public MatchOdds getById(@PathVariable Long id) {
        return service.getById(id);
    }

    @Operation(summary = "Δημιουργία νέου odds για συγκεκριμένο match")
    @PostMapping("/matches/{matchId}/odds")
    @ResponseStatus(HttpStatus.CREATED)
    public MatchOdds create(@PathVariable Long matchId, @Valid @RequestBody MatchOdds odds) {
        return service.create(matchId, odds);
    }

    @Operation(summary = "Ενημέρωση odds με ID")
    @PutMapping("/odds/{id}")
    public MatchOdds update(@PathVariable Long id, @Valid @RequestBody MatchOdds odds) {
        return service.update(id, odds);
    }

    @Operation(summary = "Διαγραφή odds με ID")
    @DeleteMapping("/odds/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}
