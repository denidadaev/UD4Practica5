package com.ieschabas.taller.modelo;

public class Bicicleta extends Vehiculo {
    private int numMarchas;
    private boolean esElectrica;

    public Bicicleta(String marca, String modelo, int añoFabricacion, boolean esElectrica, int numMarchas) {
        super(marca, modelo, añoFabricacion);
        this.esElectrica = esElectrica;
        this.numMarchas = numMarchas;
    }
    public void mostrarInfo() {
        System.out.println("");
        System.out.println("Electrico: " + esElectrica);
        System.out.println("Marca: " + getMarca());
        System.out.println("Modelo: " + getModelo());
        System.out.println("Año de Fabricación: " + getAñoFabricacion());
        System.out.println("Numero de marchas: " + numMarchas);
    }
}
