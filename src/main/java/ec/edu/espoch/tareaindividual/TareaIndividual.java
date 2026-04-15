/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package ec.edu.espoch.tareaindividual;

/**
 *
 * @author USUARIO
 */
public class TareaIndividual {

    public static void main(String[] args) {

        Driver[] drivers = new Driver[10];
        Vehicle[] vehicles = new Vehicle[10];
        Route[] routes = new Route[10];

        // Crear datos
        Driver d1 = new Driver("Alex", "Armijos", "1231", "LIC001", 5);
        Vehicle v1 = new Vehicle("V001", "ABC123", "Tesla", 500, "EN OPERACION");

        drivers[0] = d1;
        vehicles[0] = v1;

        // Crear ruta
        Route r1 = new Route("2026-04-10", "Centro", 20.5, 15, 1.5);
        r1.assignDriver(d1);
        r1.assignVehicle(v1);

        routes[0] = r1;

        // Ejecutar
        r1.registerTrip();
        r1.displayInfo();

        // Mostrar vehículos disponibles
        if (vehicles[0].isAvailable()) {
            vehicles[0].displayInfo();
        }

        // Total paquetes
        int total = routes[0].packages;
        System.out.println("Total packages: " + total);
    }
}