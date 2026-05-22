package co.edu.udea.certificacion.taller.opencart.stepdefinitions;

import co.edu.udea.certificacion.taller.opencart.models.User;
import co.edu.udea.certificacion.taller.opencart.questions.RegistrationResult;
import co.edu.udea.certificacion.taller.opencart.tasks.OpenTheRegistrationPage;
import co.edu.udea.certificacion.taller.opencart.tasks.OpenWebCart;
import co.edu.udea.certificacion.taller.opencart.tasks.RegisterTheAccount;
import io.cucumber.java.*;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.annotations.Managed;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import org.openqa.selenium.WebDriver;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;

public class OpenCartRegisterStepDefinition {

    private final Actor user = Actor.named("OpenCart user");

    @Managed(driver = "chrome", uniqueSession = true)
    private WebDriver driver;

    @Before
    public void setUp() {
        user.can(BrowseTheWeb.with(driver));
    }

    @Given("the user is on the OpenCart home page")
    public void theUserIsOnTheOpenCartHomePage() {
        user.attemptsTo(OpenWebCart.homePage());
    }

    @When("the user opens the registration page")
    public void theUserOpensTheRegistrationPage() {
        user.attemptsTo(OpenTheRegistrationPage.fromTheAccountMenu());
    }

    @When("the user completes the registration form with {string}, {string}, {string}, {string}, {string}, {string}")
    public void theUserCompletesTheRegistrationFormWith(String firstName, String lastName, String email, String password, String newsletter, String privacyPolicy) {
        User openCartUser = User.withData(
                firstName,
                lastName,
                email,
                password,
                newsletter,
                privacyPolicy
        );

        user.attemptsTo(RegisterTheAccount.with(openCartUser));
    }

    @Then("the user should see the registration message {string}")
    public void theUserShouldSeeTheRegistrationMessage(String expectedMessage) {
        user.should(seeThat(RegistrationResult.messageIs(expectedMessage)));
    }
}
