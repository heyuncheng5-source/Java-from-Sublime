package com.tt.testpkg;

public class Account {
    private String name;
    private double balance;
    private String pwd;

    //提供构造器防止绕过限制：
    public Account(String name, double balance, String pwd) {
        this.setName(name);//调用各个具有校验性质的set方法来防止构造器绕过校验
        this.setBalance(balance);
        this.setPwd(pwd);
    }

    public String getName() {
        return name;
    }

    //账户名要求长度为2~6字符：
    public void setName(String name) {
        if (name.length() >= 2 && name.length() <= 6) {
            this.name = name;
        } else {
            System.out.println("账户名要求长度为2~6字符");
            this.name = "******";
        }
    }

    public double getBalance() {
        return balance;
    }

    //账户余额应大于等于0：
    public void setBalance(double balance) {
        if (balance >= 0) {
            this.balance = balance;
        } else {
            System.out.println("账户余额应大于等于0");
            this.balance = 0;
        }
    }

    public String getPwd() {
        return pwd;
    }

    //账户密码应为六位：
    public void setPwd(String pwd) {
        if (pwd.length() == 6) {
            this.pwd = pwd;
        } else {
            System.out.println("账户密码应为六位");
            this.pwd = "000000";
        }
    }
}
