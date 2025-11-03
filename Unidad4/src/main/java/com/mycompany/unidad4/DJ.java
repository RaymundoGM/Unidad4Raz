package com.mycompany.unidad4;

public class DJ extends Unidad4 {

    private String estilo;

    public DJ(String nombre, String genero, int popularidad, String estilo) {
        super(nombre, genero, popularidad);
        this.estilo = estilo;
    }

    @Override
    public void actuar() {
        System.out.println("El DJ" + this.nom + "con el estilo " + this.estilo);
    }
}
