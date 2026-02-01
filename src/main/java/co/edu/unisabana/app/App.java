package co.edu.unisabana.app;

import co.edu.unisabana.app.modelo.Auto;
import co.edu.unisabana.app.modelo.Concesionaria;

public class App 
{
    public static void main( String[] args )
    {
        Concesionaria concesionaria = new Concesionaria();

        concesionaria.agregarAuto(new Auto("VIN001", "Corolla", "Toyota", 2023, 25000.00, true));
        concesionaria.agregarAuto(new Auto("VIN002", "Civic", "Honda", 2022, 28000.00, true));
        concesionaria.agregarAuto(new Auto("VIN003", "Mustang", "Ford", 2024, 45000.00, false));
        concesionaria.agregarAuto(new Auto("VIN004", "Camaro", "Chevrolet", 2023, 42000.00, true));
        concesionaria.agregarAuto(new Auto("VIN005", "Serie 3", "BMW", 2024, 55000.00, true));
    
        System.out.println(concesionaria.mostrarAutosDisponibles());
    }
}
