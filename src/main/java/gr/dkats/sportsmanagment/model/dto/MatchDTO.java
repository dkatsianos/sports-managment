package gr.dkats.sportsmanagment.model.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import gr.dkats.sportsmanagment.model.enums.Sport;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

@Schema(description = "Αντιπροσωπεύει έναν αγώνα")
public class MatchDTO {
    @Schema(description = "Unique ID του αγώνα", example = "1")
    private Long id;

    @Schema(description = "Περιγραφή αγώνα", example = "Derby Παναθηναϊκός - Ολυμπιακός")
    private String description;

    @Schema(description = "Ημερομηνία αγώνα", example = "2025-08-20")
    @JsonFormat(pattern = "yyyy-MM-dd")
    @NotNull(message = "Η ημερομηνία του αγώνα είναι υποχρεωτική")
    private LocalDate matchDate;

    @Schema(description = "Ώρα αγώνα", example = "20:30")
    @JsonFormat(pattern = "HH:mm") // προαιρετικό, για
    @NotNull(message = "Η ώρα του αγώνα είναι υποχρεωτική")
    private LocalTime matchTime;

    @Schema(description = "Όνομα ομάδας A", example = "Παναθηναϊκός")
    @NotBlank(message = "Η ομάδα Α είναι υποχρεωτική")
    private String teamA;

    @Schema(description = "Όνομα ομάδας B", example = "Ολυμπιακός")
    @NotBlank(message = "Η ομάδα B είναι υποχρεωτική")
    private String teamB;

    @Schema(description = "Άθλημα", example = "FOOTBALL")
    @NotNull(message = "Το άθλημα είναι υποχρεωτικό")
    private Sport sport;

    @Schema(description = "Αποτελέσματα Αγώνα")
    @Valid
    private List<MatchOddsDTO> odds;


    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public LocalDate getMatchDate() {
        return matchDate;
    }

    public void setMatchDate(LocalDate matchDate) {
        this.matchDate = matchDate;
    }

    public LocalTime getMatchTime() {
        return matchTime;
    }

    public void setMatchTime(LocalTime matchTime) {
        this.matchTime = matchTime;
    }

    public String getTeamA() {
        return teamA;
    }

    public void setTeamA(String teamA) {
        this.teamA = teamA;
    }

    public String getTeamB() {
        return teamB;
    }

    public void setTeamB(String teamB) {
        this.teamB = teamB;
    }

    public Sport getSport() {
        return sport;
    }

    public void setSport(Sport sport) {
        this.sport = sport;
    }

    public List<MatchOddsDTO> getOdds() {
        return odds;
    }

    public void setOdds(List<MatchOddsDTO> odds) {
        this.odds = odds;
    }
}