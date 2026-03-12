import org.junit.runner.RunWith;
import net.serenitybdd.cucumber.CucumberWithSerenity;
import io.cucumber.junit.CucumberOptions;

@RunWith(CucumberWithSerenity.class)
@CucumberOptions(
        features = "src/test/resources/features",
        glue = "com.bdd.steps",
        tags = "@CPDelete404",
        plugin = {"pretty", "html:target/cucumber-report.html"}
)
public class RunnerTest {
}