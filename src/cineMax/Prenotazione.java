package cineMax;

import java.util.Date;

public class Prenotazione {
    private String codPren;  //codice prenotazione
    private String codClien;  //codice del cliente che ha prenotato
    private int numBigl;        //numero dei biglietti per prenotazione
    private double prezBiglUni;//costo del biglietto unitario
    private double prezTot;   //prezzo totale dei biglietti
    private Date data;
    private StatoPrenotazione stato;
    



    public Prenotazione(String codPren, Cliente cliente, int numBigl, double prezBiglUni, double prezTot, Date data, StatoPrenotazione stato){
        this.codPren = codPren;
        this.codClien = cliente.getUsername();
        this.numBigl = numBigl;
        this.prezBiglUni = prezBiglUni; //in base al film, accederà alla classe proiezione
        this.prezTot = numBigl * prezBiglUni;
        this.data = data;
        this.stato = stato;
    }


    //getter
    public String getCodCliente(){
        return codClien;
    }
    public String getCodicePrenotazione(){
        return codPren;
    }
    public int getNumeroBiglietti(){
        return numBigl;
    }
    public double getPrezzoBigliettoUnitario(){
        return prezBiglUni;
    }
    public double getPrezzoTotale(){
        return prezTot;
    }
    public Date getDataPrenotazione(){
        return data;
    }

    public StatoPrenotazione getStatoPrenotazione(){
        return stato;
    }

    //setter
    public void setNumeroBiglietti(int numBigl){
        this.numBigl = numBigl;
        setPrezzoTotale(numBigl);
    }
    private void setPrezzoTotale(int numBigl){
        this.prezTot = numBigl * prezBiglUni;
    }
    public String getDettagli(){
        String ris = "";
        ris= "Codice prenotazione: " + codPren + "\n" +
                "Codice cliente: " + codClien + "\n" +
                "Numero biglietti: " + numBigl + "\n" +
                "Prezzo biglietto unitario: " + prezBiglUni + "\n" +
                "Prezzo totale: " + prezTot + "\n" +
                "Data prenotazione: " + data + "\n" +
                "Stato prenotazione: " + stato;
        return ris;
    }
    //altro
    private String creaCodicePrenotazione(){    //fare
        String codicePrenotazione = "";
        //prende data e ora precisa e ci aggiunge parte del codice utente (dopo vedo come fare)
        return codicePrenotazione;
    }


}
