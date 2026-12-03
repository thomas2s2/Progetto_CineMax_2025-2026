package cineMax;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;
import java.security.SecureRandom;
import java.security.NoSuchAlgorithmException;
import java.security.spec.InvalidKeySpecException;
import java.util.Base64;


public class Encript_Password {
    private static final int ITERATIONS = 60000;
    private static final int KEY_LENGTH = 256;
    private static final int SALT_LENGTH = 16;

    private String passwordHash;

    //costruttore per una nuova password
    public Encript_Password(String password){
        this.passwordHash = encrypt(password);
    }

    //costruttore per una password già presente nel csv
    public Encript_Password(String passwordHash, boolean giaCriptata){
        this.passwordHash = passwordHash;
    }

    //restituisce password criptata
    public String getPassword(){
        return passwordHash;
    }

    //modifica password genrando un nuovo hash
    public void setPassword(String password){
        this.passwordHash = encrypt(password);
    }

    //genera l'hash della password
    private String encrypt(String password){
        byte[] salt = new byte[SALT_LENGTH];
        SecureRandom random = new SecureRandom();
        random.nextBytes(salt);

        PBEKeySpec spec = new PBEKeySpec(password.toCharArray(), salt, ITERATIONS,KEY_LENGTH);
        try{
            SecretKeyFactory factory = SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256");
            byte[] hash = factory.generateSecret(spec).getEncoded();
            String saltString = Base64.getEncoder().encodeToString(salt);
            String hashString = Base64.getEncoder().encodeToString(hash);
            return ITERATIONS + ":" + saltString + ":" + hashString;
        }catch(NoSuchAlgorithmException | InvalidKeySpecException e){
            throw new IllegalStateException("Errore nella generazione dell'hash", e);
        }finally {
            spec.clearPassword();
        }
    }
    //verifica se la password inserita corrisponde a quella salvata
    public boolean controlloPassword(String password){
        try{
            String[] parti = password.split(":");

            if(parti.length != 3){
                return false;
            }

            int iterazioni = Integer.parseInt(parti[0]);

            if(iterazioni < 1 || iterazioni >1000000){
                return false;
            }

            byte[] salt = Base64.getDecoder().decode(parti[1]);
            byte[] expectedHash = Base64.getDecoder().decode(parti[2]);

            if(salt.length != SALT_LENGTH || expectedHash.length != KEY_LENGTH/8){
                return false;
            }
            PBEKeySpec spec = new PBEKeySpec(password.toCharArray(),salt,iterazioni,expectedHash.length*8);

            try{
                SecretKeyFactory factory = SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256");
                byte[] actualHash = factory.generateSecret(spec). getEncoded();
                return java.security.MessageDigest.isEqual(expectedHash,actualHash);
            }finally{
                spec.clearPassword();
            }
        }catch(NoSuchAlgorithmException | InvalidKeySpecException | IllegalArgumentException e){
            return false;
        }
    }
}