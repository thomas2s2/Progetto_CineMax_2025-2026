package cineMax;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.LinkedList;
import java.util.Date;
import java.text.SimpleDateFormat;
import java.text.ParseException;

public class GestioneUtenti extends Gestore<Utente> {   
    private LinkedList<Utente> utenti;

    public GestioneUtenti(){
        super();
        utenti = new LinkedList<>();
    }

    public LinkedList<Utente> caricaUtenti(){
        return utenti;
    }
    public void salvaUtenti(){

    }
    public Utente cerca(Utente u) { 

        for (Utente utente : utenti) { //scorre tutti gli elementi presenti nella lista

            if (utente.getUsername().equals(u.getUsername())) { //confronta lo username dell'utente presente nella lista con quello dell'utente che si vuole cercare
                return utente; //se trova una corrispondenza, restituisce l'utente trovato
            }
        }

        return null; //se termina il ciclo senza trovare corrispondenze, restituisce null
    }

//utile se il sito fa modificare gli utenti,cancellarli o farli registrare senza usare il file csv
    /*public void registraUtente(Utente u) {
        utenti.add(u);
    }
    public void modificaUtente(Utente u){
        super(u);
    }
    public void eliminaUtente(Utente u){
        super(u);
    }*/


public LinkedList<Utente> letturaUtenti() throws IOException, ParseException {
    utenti = new LinkedList<>();
    BufferedReader br = new BufferedReader(new FileReader("data/Utenti.scv"));
    String riga = br.readLine();
    while(riga != null){
        String[] dati = riga.split(",");
        String nome = dati[0];
        String cognome = dati[1];
        String username = dati[2];
        String password = dati[3];
        SimpleDateFormat formato = new SimpleDateFormat("dd/MM/yyyy");
        Date dataNascita = formato.parse(dati[4]);
        String luogoDomicilio = dati[5];
        String ruolo = dati[6];
        String email = dati[7];
        String numeroTelefono = dati[8];

        Utente u;

        if(ruolo.toUpperCase().equals("CLIENTE")){
            u = new Cliente(nome,cognome,username,password,dataNascita,luogoDomicilio, email, numeroTelefono);
        }else if(ruolo.toUpperCase().equals("BIGLIETTAIO")){
            u = new Bigliettaio(nome,cognome,username,password,dataNascita,luogoDomicilio);
        }else if(ruolo.toUpperCase().equals("PROIEZIONISTA")){
            u = new Proiezionista(nome,cognome,username,password,dataNascita,luogoDomicilio);
        }else if(ruolo.toUpperCase().equals("UTENTE")){
            u = new Utente(nome,cognome,username,password,dataNascita,luogoDomicilio);
        }else{
            //errore
        }

    }

}
}
