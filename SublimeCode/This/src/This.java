import java.util.Scanner;

public class This {
    public static void main(String[] args) {
        //任务：使用一个方法来比较两个Person对象的属性是否相同
        Scanner scannre = new Scanner(System.in);
        Person p1;
        p1 = new Person();//使用无参构造器来初始化对象的属性
        System.out.println("p1的属性是：" + p1.name + " " + p1.age);
        Person p2;
        p2 = new Person("TT", 19);
        System.out.println("调用‘compareTo’方法得出对比的结果是：" + p1.compareTo(p2));
    }
}

class Person0 {
    String name;
    int age;
    public Person0(String name, int age) {
        this.name = name;
        this.age = age;
    }
}

class Person {
    String name;
    int age;

    //先尝试创建一个无参构造器试试水：
    Person() {
        name = "TT";
        age = 1000000;
    }

    //普通构造器：
    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public boolean compareTo(Person p) {
        return this.name.equals(p.name) && this.age == p.age;
    }
}
