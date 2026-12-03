package cineMax;

import java.util.Date;

public class Cliente extends Utente{
    String email;
    String numeroTelefono;

    public Cliente(String nome, String cognome, String username, String password, Date dataNascita, String luogoDomicilio, String email, String numeroTelefono){
        super(nome,cognome,username,password,dataNascita,luogoDomicilio);
        this.email = email;
        this.numeroTelefono = numeroTelefono;
    }
}