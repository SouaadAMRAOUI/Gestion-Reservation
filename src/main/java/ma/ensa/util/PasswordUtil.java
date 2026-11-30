
package ma.ensa.util;
import java.security.MessageDigest;
import java.util.Base64;
import java.security.SecureRandom;

public class PasswordUtil {

    private static final String CARACTERES =
            "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";

    public static String genererMotDePasse() {
        SecureRandom random = new SecureRandom();
        StringBuilder password = new StringBuilder();

        for (int i = 0; i < 8; i++) {
            int index = random.nextInt(CARACTERES.length());
            password.append(CARACTERES.charAt(index));
        }

        return password.toString();
    }

    //hash

    public static String hasher(String password) {
        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            byte[] hash = digest.digest(password.getBytes("UTF-8"));

            return Base64.getEncoder().encodeToString(hash);

        } catch (Exception e) {
            throw new RuntimeException("Erreur de hachage", e);
        }
    }

}
