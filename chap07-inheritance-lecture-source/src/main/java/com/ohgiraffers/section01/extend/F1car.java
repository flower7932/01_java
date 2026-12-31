package com.ohgiraffers.section01.extend;

public class F1car extends RacingCar{

    public F1car(){
        super();
        System.out.println("F1car 기본생성자 호출됨");
    }

    //Car -> RacingCar -> F1car
    @Override
    public void stop() {
        System.out.println("F1 자동차가 멈춥니다.");
    }
}
