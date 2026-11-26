/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */



/**
 *
 * @author STUDENT
 */
public class JavaApplication53 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Car car = new Car("Toyota", "Corolla", 2022, 4);
        Motorcycle moto = new Motorcycle("Honda", "CBR", 2021, 600);

        car.displayDetails();
        moto.displayDetails();

        System.out.println(car.calculateRentalPrice(3));
        System.out.println(car.calculateRentalPrice(3, 20));
        System.out.println(moto.calculateRentalPrice(3));
        System.out.println(car);
        System.out.println(moto);
    }
    
}
