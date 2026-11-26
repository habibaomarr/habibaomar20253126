/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author STUDENT
 */
class Motorcycle extends Vehicle {
    private int engineCapacity;

    public Motorcycle(String brand, String model, int year, int engineCapacity) {
        super(brand, model, year);
        this.engineCapacity = engineCapacity;
    }

    public int getEngineCapacity() {
        return engineCapacity;
    }

    public void setEngineCapacity(int engineCapacity) {
        this.engineCapacity = engineCapacity;
    }

    @Override
    public double calculateRentalPrice(int days) {
        return days * 40;
    }

    public double calculateRentalPrice(int days, double discount) {
        return (days * 40) - discount;
    }

    @Override
    public void displayDetails() {
        super.displayDetails();
        System.out.println("Engine: " + engineCapacity + "cc");
    }

    @Override
    public String toString() {
        return "Motorcycle: " + getBrand() + " " + getModel() + ", Engine: " + engineCapacity + "cc";
    }
}