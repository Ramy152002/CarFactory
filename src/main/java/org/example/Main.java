package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {
        Car car1=CarFactory.CreateCar("Electric");
        Car car2=CarFactory.CreateCar("Gas");
        Car car3=CarFactory.CreateCar("Hybird");
        car1.accelerate();
        System.out.println(car1.getSpeed());
        System.out.println(car2.getSpeed());
        System.out.println(car3.getSpeed());
        car3.accelerate();
        car3.accelerate();
        System.out.println(car3.getSpeed());
        System.out.println(car3.getCarType());
        car3.accelerate();
        System.out.println(car3.getSpeed());
        System.out.println(car3.getCarType());
    }
}
