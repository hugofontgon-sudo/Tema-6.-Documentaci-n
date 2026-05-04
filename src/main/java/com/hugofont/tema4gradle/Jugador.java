package com.hugofont.tema4gradle;

/**
 * Representa un jugador de fútbol.
 */
public class jugador {

    /**
     * Dorsal del jugador.
     */
    private int dorsal;

    /**
     * Nombre completo del jugador.
     */
    private String nombre;

    /**
     * Habilidad como portero.
     */
    private int portero;

    /**
     * Habilidad defensiva.
     */
    private int defensa;

    /**
     * Habilidad de regate.
     */
    private int regate;

    /**
     * Habilidad de pase.
     */
    private int pase;

    /**
     * Habilidad de tiro.
     */
    private int tiro;

    /**
     * Constructor de jugador.
     *
     * @param dorsal  Número del jugador.
     * @param nombre  Nombre completo.
     * @param portero Nivel de portería.
     * @param defensa Nivel defensivo.
     * @param regate  Nivel de regate.
     * @param pase    Nivel de pase.
     * @param tiro    Nivel de tiro.
     */
    public jugador(int dorsal, String nombre, int portero,
                   int defensa, int regate, int pase, int tiro) {
        this.dorsal = dorsal;
        this.nombre = nombre;
        this.portero = portero;
        this.defensa = defensa;
        this.regate = regate;
        this.pase = pase;
        this.tiro = tiro;
    }

    public int getDorsal() {
        return dorsal;
    }

    public String getNombre() {
        return nombre;
    }

    public int getPortero() {
        return portero;
    }

    public int getDefensa() {
        return defensa;
    }

    public int getRegate() {
        return regate;
    }

    public int getPase() {
        return pase;
    }

    public int getTiro() {
        return tiro;
    }
}