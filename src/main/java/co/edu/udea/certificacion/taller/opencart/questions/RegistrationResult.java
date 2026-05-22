package co.edu.udea.certificacion.taller.opencart.questions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;

import static co.edu.udea.certificacion.taller.opencart.userinterfaces.OpenCartRegisterPage.ACCOUNT_CREATED_TITLE;

public class RegistrationResult implements Question<Boolean> {

    private final String expectedMessage;

    public RegistrationResult(String expectedMessage) {
        this.expectedMessage = expectedMessage;
    }

    @Override
    public Boolean answeredBy(Actor actor) {
        String messageFromPage = BrowseTheWeb.as(actor)
                .find(ACCOUNT_CREATED_TITLE)
                .getText()
                .trim();

        return messageFromPage.equalsIgnoreCase(expectedMessage.trim());
    }

    public static RegistrationResult messageIs(String expectedMessage) {
        return new RegistrationResult(expectedMessage);
    }
}
