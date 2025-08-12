package gr.dkats.sportsmanagment.controller;

import gr.dkats.sportsmanagment.model.dto.MatchDTO;
import gr.dkats.sportsmanagment.model.enums.Sport;
import gr.dkats.sportsmanagment.model.mapper.MatchMapper;
import gr.dkats.sportsmanagment.model.persistance.Match;
import gr.dkats.sportsmanagment.service.MatchService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/matches")
@Tag(name = "Matches", description = "Endpoints για διαχείριση αγώνων")
public class MatchController {

    private final MatchService service;
    private final MatchMapper mapper;

    public MatchController(MatchService service, MatchMapper mapper) {
        this.service = service;
        this.mapper = mapper;
    }


    @Operation(summary = "Λήψη όλων των αγώνων")
    @GetMapping
    public List<MatchDTO> getAll() {
        return service.getAll().stream()
                .map(mapper::toDto)
                .toList();
    }

    @Operation(summary = "Αναζήτηση αγώνα με ID")
    @GetMapping("/{id}")
    public Match getById(@PathVariable Long id) {
        return service.getById(id);
    }

    @PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE,
            produces = MediaType.APPLICATION_JSON_VALUE)
    @Operation(summary = "Δημιουργία αγώνα")
    @ResponseStatus(HttpStatus.CREATED)
    public ResponseEntity<MatchDTO> create(@Valid @RequestBody MatchDTO matchDTO) {
        Match saved = service.create(mapper.toEntity(matchDTO));
        return ResponseEntity.ok(mapper.toDto(saved));
    }

    @Operation(summary = "Ενημέρωση αγώνα με ID")
    @PutMapping("/{id}")
    public MatchDTO update(@PathVariable Long id, @Valid @RequestBody MatchDTO matchDTO) {
        Match updated = service.update(id, mapper.toEntity(matchDTO));
        return mapper.toDto(updated);
    }

    @Operation(summary = "Διαγραφή αγώνα με ID")
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }

    @Operation(summary = "Αναζήτηση αγώνων ανά άθλημα")
    @GetMapping("/by-sport")
    public List<MatchDTO> bySport(@RequestParam Sport sport) {
        List<Match> findMatchList = service.findBySport(sport);
        return findMatchList.stream()
                .map(mapper::toDto)
                .toList();
    }

    @Operation(summary = "Αναζήτηση αγώνων ανά ημερομηνία")
    @GetMapping("/by-date")
    public List<MatchDTO> byDate(@RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {
        List<Match> findMatchList = service.findByMatchDate(date);
        return findMatchList.stream()
                .map(mapper::toDto)
                .toList();
    }
}