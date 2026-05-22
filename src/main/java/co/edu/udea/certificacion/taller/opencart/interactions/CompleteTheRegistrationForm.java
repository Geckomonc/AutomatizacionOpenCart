package co.edu.udea.certificacion.taller.opencart.interactions;

import co.edu.udea.certificacion.taller.opencart.models.User;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Interaction;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;

import static co.edu.udea.certificacion.taller.opencart.userinterfaces.OpenCartRegisterPage.*;

public class CompleteTheRegistrationForm implements Interaction {

    private final User user;

    public CompleteTheRegistrationForm(User user) {
        this.user = user;
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Enter.theValue(user.getFirstName()).into(FIRST_NAME_INPUT),
                Enter.theValue(user.getLastName()).into(LAST_NAME_INPUT),
                Enter.theValue(user.getEmail()).into(EMAIL_INPUT),
                Enter.theValue(user.getPassword()).into(PASSWORD_INPUT)
        );

        if (user.wantsNewsletter()) {
            actor.attemptsTo(Click.on(NEWSLETTER_SWITCH));
        }

        if (user.acceptsPrivacyPolicy()) {
            actor.attemptsTo(Click.on(PRIVACY_POLICY_SWITCH));
        }

        actor.attemptsTo(Click.on(CONTINUE_BUTTON));
    }

    public static CompleteTheRegistrationForm with(User user) {
        return Tasks.instrumented(CompleteTheRegistrationForm.class, user);
    }
}
