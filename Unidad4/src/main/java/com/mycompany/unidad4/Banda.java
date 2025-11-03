package com.mycompany.unidad4;

public class Banda extends Unidad4 {

    private int integrantes;

    public Banda(String nombre, String genero, int popularidad, int integrantes) {
        super(nombre, genero, popularidad);
        this.integrantes = Math.max(1, integrantes);
    }

    @Override
    public void actuar() {
        System.out.println("La banda " + this.nom + " con los integrantes " + this.integrantes);
    }
}
