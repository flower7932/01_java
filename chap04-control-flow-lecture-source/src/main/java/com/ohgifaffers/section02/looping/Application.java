package com.ohgifaffers.section02.looping;

import com.ohgifaffers.section02.looping.A_for;

import java.util.Scanner;

public class Application {
    public static void main(String[] args) {
        A_for a_for = new A_for();
        // a_for.testSimpleForStatement();
        // a_for.testForExample1();
        // a_for.testForExample2();
        // a_for.testForExample3();
        //  a_for.testForExample4();

        B_nestedFor b_nestedFor = new B_nestedFor();
        //b_nestedFor.printTable();
        // b_nestedFor.printTable2();
        // b_nestedFor.printGuguDan();
        //b_nestedFor.printTriangleStar();

        C_while c_while = new C_while();
        // c_while.testSimpleWHileStatement();
        // c_while.testWhileExample1();
        //c_while.testDoWhileExample1();

        //--------------------------------------------------------------------------
        /* switch + do ~while */
        Scanner sc = new Scanner(System.in);
        int input = 0;

        do {
            System.out.println("=====WHile 예시 선택메뉴====");
            System.out.println("1. testSimpleWhileStatement()");
            System.out.println("2. testWhileExample1()");
            System.out.println("3. testDoWhileExample1()");
            System.out.println("메뉴 번호 입력 >>");
            input = sc.nextInt();

            switch (input) {
                case 1:
                    c_while.testSimpleWHileStatement();
                    break;
                case 2:
                    c_while.testWhileExample1();
                    break;
                case 3:
                    c_while.testDoWhileExample1();
                    break;
                case 0:
                    System.out.println("====프로그램 종료====");
                    break;
                default:
                    System.out.println("메뉴에 없는 번호입니다)");
            }
            
        } while (input != 0);

    }
}
