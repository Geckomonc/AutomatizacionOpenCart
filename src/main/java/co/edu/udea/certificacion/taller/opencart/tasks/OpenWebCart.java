package co.edu.udea.certificacion.taller.opencart.tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Open;

public class OpenWebCart implements Task {

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(Open.browserOn().thePageNamed("pages.opencartUrl"));
    }

    public static OpenWebCart homePage() {
        return Tasks.instrumented(OpenWebCart.class);
    }
}
