package app;

import vehicles.Car;
import vehicles.ElectricCar;

public class Main {
    public static void main(String[] args) {
        Car myCar = new Car(
                "Максим Плотников",
                "123456",
                "бензиновый"
        );

        System.out.println("Владелец: " + myCar.getOwnerName());
        System.out.println("Номер страховки: " + myCar.getInsuranceNumber());
        System.out.println("Тип двигателя: " + myCar.getEngineType());

        ElectricCar myElectricCar = new ElectricCar(
                "Иван Иванович",
                "654321",
                99
        );

        System.out.println("Владелец: " + myElectricCar.getOwnerName());
        System.out.println("Номер страховки: " + myElectricCar.getInsuranceNumber());
        System.out.println("Тип двигателя: " + myElectricCar.getEngineType());
        System.out.println("Емкость батареи: " + myElectricCar.getBatteryCapacity());
    }
}