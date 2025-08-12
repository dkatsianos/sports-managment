package gr.dkats.sportsmanagment.model.exception;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.ConstraintViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RestControllerAdvice
public class GenericExceptionHandler {

    private ApiError buildError(HttpStatus status, String message, HttpServletRequest req) {
        return new ApiError(
                OffsetDateTime.now().toString(),
                status.value(),
                status.getReasonPhrase(),
                message,
                req.getRequestURI()
        );
    }

    // 400 – Validation από @Valid σε @RequestBody (DTO) -> ΕΠΙΣΤΡΟΦΗ ΟΛΩΝ ΤΩΝ ΛΑΘΩΝ
    @ExceptionHandler({MethodArgumentNotValidException.class})
    public ResponseEntity<Map<String, Object>> handleMethodArgNotValid(
            MethodArgumentNotValidException ex, HttpServletRequest req) {

        List<Map<String, String>> errorList = new ArrayList<>();

        // Field errors (π.χ. odds[0].odd)
        ex.getBindingResult().getFieldErrors().forEach(err -> {
            Map<String, String> e = new LinkedHashMap<>();
            e.put("field", err.getField());
            e.put("message", err.getDefaultMessage());
            errorList.add(e);
        });

        // Object-level errors (class-level constraints), προαιρετικά
        ex.getBindingResult().getGlobalErrors().forEach(err -> {
            Map<String, String> e = new LinkedHashMap<>();
            e.put("object", err.getObjectName());
            e.put("message", err.getDefaultMessage());
            errorList.add(e);
        });

        Map<String, Object> body = new LinkedHashMap<>();
        body.put("timestamp", OffsetDateTime.now().toString());
        body.put("status", HttpStatus.BAD_REQUEST.value());
        body.put("error", HttpStatus.BAD_REQUEST.getReasonPhrase());

        // Συνοπτικό μήνυμα (optional)
        String summary = errorList.stream()
                .map(m -> (m.containsKey("field") ? m.get("field") : m.get("object")) + ": " + m.get("message"))
                .collect(Collectors.joining("; "));
        body.put("message", summary);
        body.put("path", req.getRequestURI());
        body.put("errors", errorList);

        return ResponseEntity.badRequest().body(body);
    }

    // 400 – Validation από @Validated σε @RequestParam/@PathVariable
    @ExceptionHandler(ConstraintViolationException.class)
    public ResponseEntity<ApiError> handleConstraintViolation(
            ConstraintViolationException ex, HttpServletRequest req) {

        String msg = ex.getConstraintViolations().stream()
                .map(v -> v.getPropertyPath() + ": " + v.getMessage())
                .collect(Collectors.joining("; "));

        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(buildError(HttpStatus.BAD_REQUEST, msg, req));
    }

    // 400 – Κακό JSON / λάθος τύποι (π.χ. λάθος format για LocalDate/enum)
    @ExceptionHandler(org.springframework.http.converter.HttpMessageNotReadableException.class)
    public ResponseEntity<ApiError> handleNotReadable(
            org.springframework.http.converter.HttpMessageNotReadableException ex, HttpServletRequest req) {

        ex.getMostSpecificCause();
        String msg = ex.getMostSpecificCause().getMessage();
        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(buildError(HttpStatus.BAD_REQUEST, msg, req));
    }

    // 409 – Παραβίαση constraints στη βάση (unique, not null, foreign key)
    @ExceptionHandler(org.springframework.dao.DataIntegrityViolationException.class)
    public ResponseEntity<ApiError> handleDataIntegrity(
            org.springframework.dao.DataIntegrityViolationException ex, HttpServletRequest req) {

        ex.getMostSpecificCause();
        String msg = ex.getMostSpecificCause().getMessage();
        return ResponseEntity
                .status(HttpStatus.CONFLICT)
                .body(buildError(HttpStatus.CONFLICT, msg, req));
    }

    // 404 – Αν πετάς χειροκίνητα όταν δεν βρίσκεις entity
    @ExceptionHandler(java.util.NoSuchElementException.class)
    public ResponseEntity<ApiError> handleNotFound(
            java.util.NoSuchElementException ex, HttpServletRequest req) {

        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(buildError(HttpStatus.NOT_FOUND, ex.getMessage(), req));
    }

    // 400 – Κακό αίτημα από business rules
    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<ApiError> handleIllegalArg(
            IllegalArgumentException ex, HttpServletRequest req) {

        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(buildError(HttpStatus.BAD_REQUEST, ex.getMessage(), req));
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<Map<String, Object>> handleAll(Exception ex, HttpServletRequest req) {
        ex.printStackTrace();
        Map<String, Object> body = Map.of(
                "timestamp", OffsetDateTime.now().toString(),
                "status", HttpStatus.INTERNAL_SERVER_ERROR.value(),
                "error", HttpStatus.INTERNAL_SERVER_ERROR.getReasonPhrase(),
                "message", "Κάτι πήγε στραβά. Δοκίμασε ξανά ή επικοινώνησε με το support.",
                "path", req.getRequestURI()
        );
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(body);
    }
}
