package com.tt.mainpkg;

import com.tt.testpkg.Account;

public class RejisterAccount {
    public static void main(String[] args) {
        Account tt = new Account("tt", 1, "123456");//没有无参构造器后(保留三参构造器)就要求新建对象时直接将field填入括号
        System.out.println("以下为注册结果：=======");
        System.out.println(tt.getName() + "\n" + tt.getBalance() + "\n" + tt.getPwd());
    }
}
