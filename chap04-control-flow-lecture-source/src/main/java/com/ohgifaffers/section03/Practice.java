package com.ohgifaffers.section03;

import java.util.Scanner;

public class Practice {
    private static Object label;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);


        System.out.println("정수를 입력하세요 : ");
        int a = sc.nextInt();
        if (a % 2 == 0) {
            System.out.println("짝수입니다");
        } else {
            System.out.println("홀수입니다");


        }
    }
}
