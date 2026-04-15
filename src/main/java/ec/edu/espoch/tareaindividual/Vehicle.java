/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ec.edu.espoch.tareaindividual;

/**
 *
 * @author USUARIO
 */
public class Vehicle {
    String internalCode;
    String plate;
    String brand;
    double maxLoad;
    double batteryLevel;
    String status;

    public Vehicle(String internalCode, String plate, String brand, double maxLoad, String status) {
        this.internalCode = internalCode;
        this.plate = plate;
        this.brand = brand;
        this.maxLoad = maxLoad;
        this.status = status;
        this.batteryLevel = 100;
    }

    public boolean isAvailable() {
        return status.equals("EN OPERACION") && batteryLevel > 0;
    }

    public void updateBattery(double used) {
        batteryLevel = used;
    }

  public void displayInfo() {
    System.out.println("Vehicle: " + plate + " | Code: " + internalCode + " | Brand: " + brand + " | MaxLoad: " + maxLoad + " | Battery: " + batteryLevel + " | Status: " + status);
  }
}