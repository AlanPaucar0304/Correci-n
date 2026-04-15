/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ec.edu.espoch.tareaindividual;

/**
 *
 * @author USUARIO
 */
public class Driver {
    String firstName;
    String lastName;
    String idNumber;
    String licenseNumber;
    int yearsExperience;

    public Driver(String firstName, String lastName, String idNumber, String licenseNumber, int yearsExperience) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.idNumber = idNumber;
        this.licenseNumber = licenseNumber;
        this.yearsExperience = yearsExperience;
    }

    public void displayInfo() {
        System.out.println("Name: " + firstName + " " + lastName + " | ID: " + idNumber + " | License: " + licenseNumber + " | Experience: " + yearsExperience);
    }
}