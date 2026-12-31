package com.ohgiraffers.section01.polymorphism;

public class Application4 {
    public static void main(String[] args) {

        Animal a1 = getAnmal(1);
        Animal a2 = getAnmal(2);
        Animal a3 = getAnmal(3);
        Animal a4 = getAnmal(4);

        a1.sleep();
        a2.sleep();
        a3.sleep();
        a4.sleep();
    }



    /* 반환형 + 다형성(업캐스팅) */
    public static Animal getAnmal(int num){
        Animal animal = null;

        switch (num){
            case 1 : animal = new Animal(); break;
            case 2 : animal = new Tiger(); break;
            case 3 : animal = new Goat(); break;
            case 4 : animal = new Rabbit(); break;
        }

        return animal;
    }
}
