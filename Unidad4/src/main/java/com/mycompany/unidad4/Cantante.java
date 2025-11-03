package com.mycompany.unidad4;

public class Cantante extends Unidad4 {

    private String cancionPopular;

    public Cantante(String nombre, String genero, int popularidad, String cancionMasPopular) {
        super(nombre, genero, popularidad);
        this.cancionPopular = cancionPopular;
    }

    public void actuar() {
        System.out.println(this.nom + "canta" + this.cancionPopular);
    }
}
