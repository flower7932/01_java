package com.ohgiraffers.section02.protect;

import com.ohgiraffers.section02.finalkeyword.Superclass;

public class Child2 {
    public void method(){
        Superclass s = new Superclass();

        // Child2 클래스는 SuperClass를 상속 받지 않아
        // protected 접근불가
        // s.test3();
        s.test4();
    }
}
