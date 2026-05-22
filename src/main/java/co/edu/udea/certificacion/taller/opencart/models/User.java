package co.edu.udea.certificacion.taller.opencart.models;

public class User {
    private final String firstName;
    private final String lastName;
    private final String email;
    private final String password;
    private final boolean newsletter;
    private final boolean privacyPolicy;

    public User(String firstName, String lastName, String email, String password, String newsletter, String privacyPolicy) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = buildUniqueEmail(email);
        this.password = password;
        this.newsletter = parseBoolean(newsletter);
        this.privacyPolicy = parseBoolean(privacyPolicy);
    }

    public static User withData(String firstName, String lastName, String email, String password, String newsletter, String privacyPolicy) {
        return new User(firstName, lastName, email, password, newsletter, privacyPolicy);
    }

    private static String buildUniqueEmail(String email) {
        String timestamp = String.valueOf(System.currentTimeMillis());

        return email
                .replace("{timestamp}", timestamp)
                .replace("{random}", timestamp);
    }

    private static boolean parseBoolean(String value) {
        if (value == null) {
            return false;
        }

        String normalizedValue = value.trim().toLowerCase();

        return normalizedValue.equals("yes")
                || normalizedValue.equals("true")
                || normalizedValue.equals("si")
                || normalizedValue.equals("sí")
                || normalizedValue.equals("1");
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getEmail() {
        return email;
    }

    public String getPassword() {
        return password;
    }

    public boolean wantsNewsletter() {
        return newsletter;
    }

    public boolean acceptsPrivacyPolicy() {
        return privacyPolicy;
    }
}