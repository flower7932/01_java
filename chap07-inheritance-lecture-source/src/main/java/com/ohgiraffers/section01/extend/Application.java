package com.ohgiraffers.section01.extend;

public class Application {
    public static void main(String[] args) {
        Car car = new Car();
        car.stop();
        car.soundHorn();
        car.run();
        car.soundHorn();
        car.stop();

        System.out.println("--------------------");
        FireCar fireCar = new FireCar();
        fireCar.stop();
        fireCar.soundHorn();
        fireCar.run();
        fireCar.soundHorn();
        fireCar.stop();
        fireCar.sprayWater();


        System.out.println("--------------------");
        RacingCar racingCar = new RacingCar();
        racingCar.stop();
        racingCar.soundHorn();
        racingCar.run();
        racingCar.soundHorn();
        racingCar.stop();
        racingCar.useBooster();

        System.out.println("--------------------");
        F1car f1car = new F1car();
        f1car.run();
        f1car.soundHorn();
        f1car.useBooster();
        f1car.stop();

    }
}
