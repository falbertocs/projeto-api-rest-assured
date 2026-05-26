package runner;

import org.junit.runner.RunWith;
import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(
    features = "src/test/resources", // Onde está o seu arquivo .feature
    glue = "steps",                  // Onde está o seu código Java (CepSteps)
    plugin = {"pretty"}              // Deixa o console bonitinho
)
public class Runner {
    // Esta classe fica vazia, ela serve apenas como o botão "Play"
}