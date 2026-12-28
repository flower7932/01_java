package org.level2;

public class Application1 {
    public static void main(String[] args) {
        RandomMarker rm = new RandomMarker();

        System.out.println("1 ~ 100 난수 : " + rm.generate());
        System.out.println("50 ~ 60 난수 : " + rm.generateInRange(50,60));
    }

}
