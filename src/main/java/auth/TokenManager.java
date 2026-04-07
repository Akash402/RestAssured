package auth;

import config.ConfigReader;
import java.time.LocalDateTime;

public class TokenManager {

    private static String token;
    private static LocalDateTime tokenCreatedTime;

    public static String getToken() {
        if(token == null || isTokenExpired()) {
            token =  AuthService.generateToken();
            tokenCreatedTime = LocalDateTime.now();
        }

        return token;
    }

    private static boolean isTokenExpired() {
        if (tokenCreatedTime == null) {
            return true;
        }

        int expiryMinutes = Integer.parseInt(ConfigReader.get("tokenExpiryMinutes"));
        return LocalDateTime.now().isAfter(tokenCreatedTime.plusMinutes(expiryMinutes));
    }
}
