package com.tt.modifier;

public class Main {
    public static void main(String[] args) {
        UnderstandModifier t1 = new UnderstandModifier();
        t1.print();
        Test t2 = new Test();
        t2.print();
        com.tt.differentpkg.Test t3 = new com.tt.differentpkg.Test();
        t3.print();
    }
}
