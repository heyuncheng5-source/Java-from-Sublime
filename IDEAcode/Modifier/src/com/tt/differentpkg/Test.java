package com.tt.differentpkg;

import com.tt.modifier.UnderstandModifier;

public class Test {
    public void print() {
        UnderstandModifier t3 = new UnderstandModifier();
        System.out.println(t3.n1);//不同包下只能访问由public修饰的了
    }
}
