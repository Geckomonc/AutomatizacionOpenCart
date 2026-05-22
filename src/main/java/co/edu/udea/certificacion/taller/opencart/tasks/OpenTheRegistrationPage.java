package co.edu.udea.certificacion.taller.opencart.tasks;

import co.edu.udea.certificacion.taller.opencart.utils.Wait;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.waits.WaitUntil;

import static co.edu.udea.certificacion.taller.opencart.userinterfaces.OpenCartRegisterPage.MY_ACCOUNT_MENU;
import static co.edu.udea.certificacion.taller.opencart.userinterfaces.OpenCartRegisterPage.REGISTER_OPTION;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;


public class OpenTheRegistrationPage implements Task {

    @Override
    public <T extends Actor> void performAs(T actor) {
        Wait.aLittleBitTime(10000);
        actor.attemptsTo(
                Click.on(MY_ACCOUNT_MENU),
                Click.on(REGISTER_OPTION)
        );
    }

    public static OpenTheRegistrationPage fromTheAccountMenu() {
        return Tasks.instrumented(OpenTheRegistrationPage.class);
    }
}
