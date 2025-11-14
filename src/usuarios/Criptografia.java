package usuarios;

import java.security.MessageDigest;

public class Criptografia {

    public static String criptografar(String texto) {

        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            byte[] hash = md.digest(texto.getBytes("UTF-8"));

            StringBuilder sb = new StringBuilder();
            for (byte b : hash) {
                sb.append(String.format("%02X", b));
            }

            return sb.toString();

        } catch (Exception e) {
            return null;
        }
    }
}
