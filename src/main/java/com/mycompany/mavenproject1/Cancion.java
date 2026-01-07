/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.mavenproject1;

/**
 *
 * @author ignac
 */
public class Cancion {

    // Variables de la clase
    private String titulo,artista; // titulo de la cancion
    private int tiempoDuracion; // en segundos
    private boolean favorita; // true: si, false: no
    private char descargada; // yes: y, no: n
    
    // Metodo constructor con y sin parametros
    public Cancion() {
    }
    
    public Cancion (String titulo, String artista, int tiempoDuracion, boolean favorita, char descargada) {
        this.titulo = titulo;
        this.artista = artista;
        this.tiempoDuracion = tiempoDuracion;
        this.favorita = favorita;
        this.descargada = descargada;
    }
    
    // Metodos acceder y modificar
    public String getTitulo() {
        return titulo;
    }
    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }
    
    public String getArtista() {
        return artista;
    }
    public void setArtista(String artista) {
        this.artista = artista;
    }
    
    public int getTiempoDuracion() {
        return tiempoDuracion;
    }
    public void setTiempoDuracion(int tiempoDuracion) {
        this.tiempoDuracion = tiempoDuracion;
    }
    
    public boolean getFavorita() {
        return favorita;
    }
    public void setFavorita(boolean favorita) {
        this.favorita = favorita;
    }
    
    public char getDescargada() {
        return descargada;
    }
    public void setDescargada(char descargada) {
        this.descargada = descargada;
    }
   
}
 