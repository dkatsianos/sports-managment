package gr.dkats.sportsmanagment;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@OpenAPIDefinition(
        info = @Info(
                title = "Sports API",
                version = "v1",
                description = "Match & MatchOdds endpoints",
                termsOfService = "https://example.com/terms"
        )
)
public class SportsmanagmentApplication {
    public static void main(String[] args) {
        SpringApplication.run(SportsmanagmentApplication.class, args);
        System.out.println("Hello World! The application has started successfully.");
    }

}
