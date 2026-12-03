package cineMax;

import java.util.LinkedList;

public abstract class Gestore<T> { //T è il tipo generico

    protected LinkedList<T> elementi; //elementi è la lista degli elementi da cercare

    public Gestore() {
        elementi = new LinkedList<>();
    }

    public abstract T cerca(T elemento); //è astratto perchè ogni sottoclasse dovrà defnirne il comportamento
}

