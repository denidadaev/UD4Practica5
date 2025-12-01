package com.ieschabas.taller.modelo;

public class Coche extends Vehiculo {
    private int numeroPuertas;
    private boolean electrico;

    public Coche(String marca, String modelo, int añoFabricacion, boolean electrico, int numeroPuertas) {
        super(marca, modelo, añoFabricacion);
        this.electrico = electrico;
        this.numeroPuertas = numeroPuertas;
    }

    public void mostrarInfo(){
        System.out.println("");
        System.out.println("Numero Puertas: " + numeroPuertas);
        System.out.println("Electrico: " + electrico);
        System.out.println("Marca: " + getMarca());
        System.out.println("Modelo: " + getModelo());
        System.out.println("Año de Fabricación: " + getAñoFabricacion());
    }

}
