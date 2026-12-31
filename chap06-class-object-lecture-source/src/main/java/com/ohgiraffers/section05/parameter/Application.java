package com.ohgiraffers.section05.parameter;

import java.util.Arrays;

public class Application {
    public static void main(String[] args) {
        /* 메서드 호출 시 전달 가능한 자료형
        * - 기본 자료형(실제 값(data) 저장)
        * - 기본 자료형 배열, 클래스 자료형, 클래스 자료형 배열, 가변 인자
        *   (주소 값(reference) 저장)
        * */

        ParameterTest pt = new ParameterTest();


        //메서드 호출 시 전달인자에 작성된 변수는
        // 변수가 아닌 "저장된 값만 복사"해서 메서드로 전달한다.
        int num = 0;
        pt.testPrimitiveTypeParameter(num);
        System.out.println("num = " + num);
        
        int[] arr = {1,2,3,4,5};
        pt.testPrimitiveTypeArrayParameter(arr);
        // 배열 참조 주소가 복사되서 전달(얕은복사)
        System.out.println("arr[0] = " + arr[0]); //1? 100? -> 100

        // r1에 저장된 값 == 생성된 Rectangle 인스턴스 잠조 주소
        Rectangle r1 =new Rectangle(0,0);
        pt.testClassTypeParameter(r1); // 주소만 복사해서 전달(얕은 복사)
        System.out.println("width : " + r1.getWidth());
        System.out.println("height : " + r1.getHeight());

        pt.testVariableLengthArrayParameter("최진훈", "농구","베이킹","게임","여행","음악듣기","캠핑","주짓수");
        pt.testVariableLengthArrayParameter("이상민", "스타벅스가기","선생님 커피사오기","복습하기","러닝하기");
    }
}
