package com.mycompany.unidad4;

public abstract class Unidad4 {

    protected String nom;
    protected String genero;
    protected int ranking;

    public Unidad4(String nombre, String genero, int popularidad) {
        this.nom = nombre;
        this.genero = genero;
        this.ranking = Math.max(1, Math.min(100, popularidad));
    }

    public void presentarse() {
        System.out.println("Bienvenido " + this.nom + "con el genero" + this.genero);

    }

    public abstract void actuar();

    public void despedirse() {
        System.out.println("Gracias por acompañarnos");
    }
}
