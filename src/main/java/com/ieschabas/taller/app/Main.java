package com.ieschabas.taller.app;

import com.ieschabas.taller.modelo.Bicicleta;
import com.ieschabas.taller.modelo.Coche;
import com.ieschabas.Interfaces.Repostable;

public class Main {
    public static void main(String[] args) {
        System.out.println("<<<<<<<VEHÍCULOS EN EL TALLER>>>>>");

        Coche coche = new Coche("Tesla", "Model 3", 2021, true, 4);
        Bicicleta bici = new Bicicleta("BH", "Urban", 2019, false, 5);


        System.out.print("Coche: ");
        coche.mostrarInfo();
        if (coche instanceof Repostable) {
            ((Repostable) coche).repostar();
        }
        System.out.println();

        System.out.print("Bicicleta: ");
        bici.mostrarInfo();
    }
}
