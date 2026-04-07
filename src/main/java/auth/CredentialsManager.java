package auth;

public class CredentialsManager {
    public static String getEmail() {
        String email = System.getenv("API_EMAIL");
        if (email == null || email.isBlank()) {
            throw new RuntimeException("Environment variable API_EMAIL has not been set or is blank");
        }

        return email;
    }

    public static String getPassword() {
        String password = System.getenv("API_PASSWORD");
        if (password == null || password.isBlank()) {
            throw new RuntimeException("Environment variable API_PASSWORD has not been set or is blank");
        }

        return password;
    }
}
