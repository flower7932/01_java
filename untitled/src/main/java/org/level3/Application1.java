package org.level3;

import java.util.Scanner;

public class Application1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("첫번째 정수 : ");
        int first = sc.nextInt();
        System.out.println("두번째 정수 : ");
        int second = sc.nextInt();
        System.out.println("연산 기호 입력");
        char op = sc.next().charAt(0);
        int result = 0;

        switch (op){
            case '+' : result = first + second; break;
            case '-' : result = first - second; break;
            case '*' : result = first * second; break;
            case '/' : result = first / second; break;


        }
        System.out.printf("%d %c %d = %d\n", first, op, second, result);
    }

}
