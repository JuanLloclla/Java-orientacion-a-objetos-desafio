package com.aluracursos.radioalura.modelos;

public class Audio {
    private String titulo;
    private int totalReproducciones;
    private int totalDeMeGusta;
    private int clasificacion;

    // getter and setter
    public String getTitulo() {return titulo;}
    public void setTitulo(String titulo) {this.titulo = titulo;}

    public int getClasificacion() {return clasificacion;}
    public void setClasificacion(int clasificacion) {this.clasificacion = clasificacion;}

    public int getTotalReproducciones() {return totalReproducciones;}
    public void setTotalReproducciones(int totalReproducciones) {this.totalReproducciones = totalReproducciones;}

    public int getTotalDeMeGusta() {return totalDeMeGusta;}
    public void setTotalDeMeGusta(int totalDeMeGusta) {this.totalDeMeGusta = totalDeMeGusta;}

    // metodos
    public void meGusta(){
        this.totalDeMeGusta++;
    }

    public void reproduce(){
        this.totalReproducciones++;
    }
}
