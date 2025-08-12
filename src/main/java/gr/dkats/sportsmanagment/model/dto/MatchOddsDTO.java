package gr.dkats.sportsmanagment.model.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;


public class MatchOddsDTO {
    @Schema(description = "Unique ID του αποτελέσματος", example = "1")
    private Long id;

    @Schema(description = "Specifier αποτελέσματος", example = "X")
    @Pattern(regexp = "^(1|2|[Xx])$", message = "Το specifier πρέπει να είναι 1, 2 ή Χ")
    @NotBlank(message = "Ο specifier δεν μπορεί να είναι κενή ή null")
    private String specifier;

    @Schema(description = "Απόδοση αποτελέσματος", example = "1.25")
    @NotNull(message = "Ο odd δεν μπορεί να είναι κενή ή null")
    @Positive(message = "Το odd πρέπει να είναι > 0")
    private Double odd;


    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getSpecifier() {
        return specifier;
    }

    public void setSpecifier(String specifier) {
        this.specifier = specifier;
    }

    public Double getOdd() {
        return odd;
    }

    public void setOdd(Double odd) {
        this.odd = odd;
    }

}