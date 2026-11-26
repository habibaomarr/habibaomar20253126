/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author STUDENT
 */
public class Vehicle {
    private String brand;
    private String model;
    private int year;

    public Vehicle(String brand, String model, int year) {
        this.brand = brand;
        this.model = model;
        this.year = year;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public double calculateRentalPrice(int days) {
        return days * 50;
    }

    public double calculateRentalPrice(int days, double discount) {
        return (days * 50) - discount;
    }

    public void displayDetails() {
        System.out.println(brand + " " + model + " (" + year + ")");
    }

    @Override
    public String toString() {
        return "Vehicle: " + brand + " " + model + " (" + year + ")";
}
}