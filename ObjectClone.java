/*GitHub2026-12-19PM*/
public class ObjectClone {
    public static void main(String[] args) {
        //任务：克隆一个Person对象
        Person p ;
        p = new Person();
        p.name = "TT";
        p.age = 19;
        CloneUtils cloneTools;
        cloneTools = new CloneUtils();
        Person p2 = cloneTools.copy(p);
        System.out.println("p的名字是：" + p.name + "\np的年龄是：" + p.age);
        System.out.println("p2的名字是：" + p2.name + "\np2的年龄是：" + p2.age);
        System.out.println("比较p与p2的结果是：" + (p == p2));
    }
}

class Person {
    String name;
    int age;
}
class CloneUtils {
    public Person copy(Person p) {
        Person p2;
        p2 = new Person();
        p2.name = p.name;
        p2.age = p.age;
        return p2;
    }
}
