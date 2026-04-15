/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ec.edu.espoch.tareaindividual;

/**
 *
 * @author USUARIO
 */
public class Route {
    String date;
    String zone;
    double distance;
    int packages;
    double estimatedTime;
    Driver driver;
    Vehicle vehicle;

    public Route(String date, String zone, double distance, int packages, double estimatedTime){
        this.date = date;
        this.zone = zone;
        this.distance = distance;
        this.packages = packages;
        this.estimatedTime = estimatedTime;
    }

    public void assignDriver(Driver d) {
        this.driver = d;
    }

    public void assignVehicle(Vehicle v) {
        this.vehicle = v;
    }

    public void registerTrip() {
        System.out.println("Trip: " + zone +
            " | Packages: " + packages +
            " | Distance: " + distance +
            " | Date: " + date);
    }

    public void displayInfo() {
        System.out.println("Route: " + zone +
            " | Driver: " + driver.firstName +
            " | Vehicle: " + vehicle.plate +
            " | Time: " + estimatedTime);
    }
}