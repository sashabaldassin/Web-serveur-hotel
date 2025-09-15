package com.uca.dao;


import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

public class _Hash {
        public static String sha256(String password) {
            try {
                // Créez un objet MessageDigest avec l'algorithme SHA-256
                MessageDigest digest = MessageDigest.getInstance("SHA-256");

                // Mettez les données à hacher dans l'objet digest
                byte[] hashedBytes = digest.digest(password.getBytes());

                // Convertissez le tableau de bytes en une représentation hexadécimale
                StringBuilder hexString = new StringBuilder();
                for (byte hashedByte : hashedBytes) {
                    String hex = Integer.toHexString(0xff & hashedByte);
                    if (hex.length() == 1) {
                        hexString.append('0');
                    }
                    hexString.append(hex);
                }

                // Retournez le hachage SHA-256 en tant que chaîne de caractères
                return hexString.toString();

            } catch (NoSuchAlgorithmException e) {
                e.printStackTrace();
                // En cas d'erreur, retournez une chaîne vide ou lancez une exception, selon votre cas d'utilisation.
                return ""; // ou lancez une exception comme throw new RuntimeException(e);
            }
        }
}
