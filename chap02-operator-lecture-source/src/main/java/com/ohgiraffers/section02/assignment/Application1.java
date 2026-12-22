package com.ohgiraffers.section02.assignment;

public class Application1 {
    public static void main(String[] args) {
        /* 대입 연산자 (A = B)
        * - B를 A에 대입하는 연산자
        *
        * 복합 대입 연산자 (A += B) == */

        int num = 12; // 대입 연산자
        System.out.println("num = " + num); //12

        num += 3; // num = num + 3
        System.out.println("num = " + num); //15
        
        num -= 5; // num = num -5 
        System.out.println("num = " + num); //10

        num *= 2; // num = num * 2
        System.out.println("num = " + num); //20
        
        num /= 6;
        System.out.println("num = " + num); // num 자료형이 int라서 소수점 사라지고 3
        
        num %= 2;
        System.out.println("num = " + num);
    }
}
