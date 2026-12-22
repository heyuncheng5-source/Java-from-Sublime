package com.tt.modifier;

public class Test {
    public void print() {
        UnderstandModifier t2 = new UnderstandModifier();
        //测试：在同一个包下访问各属性：
        System.out.println(t2.n1 + " " + t2.n2 + " " + t2.n3);//访问n4(由private修饰)会被拒
    }
}
