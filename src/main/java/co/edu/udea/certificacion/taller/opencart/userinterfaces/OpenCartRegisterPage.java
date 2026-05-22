package co.edu.udea.certificacion.taller.opencart.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class OpenCartRegisterPage {

    public static final Target MY_ACCOUNT_MENU = Target.the("My Account menu")
            .locatedBy("//a[@title='My Account']");

    public static final Target REGISTER_OPTION = Target.the("Register option")
            .locatedBy("//a[normalize-space()='Register']");

    public static final Target FIRST_NAME_INPUT = Target.the("First name input")
            .located(By.id("input-firstname"));

    public static final Target LAST_NAME_INPUT = Target.the("Last name input")
            .located(By.id("input-lastname"));

    public static final Target EMAIL_INPUT = Target.the("Email input")
            .located(By.id("input-email"));

    public static final Target PASSWORD_INPUT = Target.the("Password input")
            .located(By.id("input-password"));

    public static final Target NEWSLETTER_SWITCH = Target.the("Newsletter switch")
            .located(By.id("input-newsletter"));

    public static final Target PRIVACY_POLICY_SWITCH = Target.the("Privacy Policy switch")
            .located(By.name("agree"));

    public static final Target CONTINUE_BUTTON = Target.the("Continue button")
            .locatedBy("//button[@type='submit' and normalize-space()='Continue']");

    public static final Target ACCOUNT_CREATED_TITLE = Target.the("Account created title")
            .locatedBy("//h1[contains(normalize-space(), 'Your Account Has Been Created!')]");
}
