package co.edu.udea.certificacion.taller.opencart.tasks;

import co.edu.udea.certificacion.taller.opencart.interactions.CompleteTheRegistrationForm;
import co.edu.udea.certificacion.taller.opencart.models.User;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;

public class RegisterTheAccount implements Task {

    private final User user;

    public RegisterTheAccount(User user) {
        this.user = user;
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(CompleteTheRegistrationForm.with(user));
    }

    public static RegisterTheAccount with(User user) {
        return Tasks.instrumented(RegisterTheAccount.class, user);
    }
}
