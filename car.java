/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author STUDENT
 */
class Car extends Vehicle {
     private int doorNumbers;

    public Car(String brand, String model, int year, int doorNumbers) {
        super(brand, model, year);
        this.doorNumbers = doorNumbers;
    }

    public int getDoorNumbers() {
        return doorNumbers;
    }

    public void setDoorNumbers(int doorNumbers) {
        this.doorNumbers = doorNumbers;
    }

    @Override
    public double calculateRentalPrice(int days) {
        return days * 80;
    }

    public double calculateRentalPrice(int days, double discount) {
        return (days * 80) - discount;
    }

    @Override
    public void displayDetails() {
        super.displayDetails();
        System.out.println("Doors: " + doorNumbers);
    }

    @Override
    public String toString() {
        return "Car: " + getBrand() + " " + getModel() + ", Doors: " + doorNumbers;
}
}
