/*GitHub2026-12-18PM*/
public class ObjectAndMethod {
    public static void main(String[] args) {
        //入门OOP
        //先试着声明一个变量(它是一个Person类型的引用变量)：
        Person myPerson;//这里的myPerson只是一个变量名。
        //再使用new Person()来真正创建(实例化)一个对象
        myPerson = new Person();/*这里刚创建(实例化)出来的对象是new Person()在JVM堆内存里造出来的那个实体
                                  而变量myPerson则指向了这个对象*/
        //为myPerson的对象的field赋值：
        myPerson.name = "TT";
        myPerson.age = 19;
        myPerson.gender = "male";
        System.out.println(myPerson.name + "\n" + myPerson.age + "\n" + myPerson.gender);
        //然后尝试调用方法：
        myPerson.speak();
        double sum = myPerson.getSum(1, 2);//接收getSum的返回值
        System.out.println("由方法‘getSum’计算得出：" + sum);
    }
}

//创建一个类：（即自定义一个数据类型，准确地来讲它是一种引用数据类型）
class Person {
  //先添加点field(属性)：
    String name;
    int age;
    String gender;
  //接下来添加类的成员方法：
    public void speak() {/*1.public:说明这个方法是公开的。
                           2.void:表示该方法不返回值(但也可以用return提前结束)。
                           3.speak:起的方法名，无固定值。
                           4.最后跟着的()是形参列表，里面是空的话就表明该方法不会接收什么东西。
                           5.{}里是方法体，里面写需要执行的代码。*/
        System.out.println("我是谁");
    }

    public double getSum(double num1, double num2) {/*1.public的作用同上。
                                             2.double:表明调用该方法将会返回double值。
                                             3.getSum:同样也只是一个自定义的方法名。
                                             4.(double num1, double num2):这次形参列表里有东西了:
                                               它里面的double num1和double num2是该方法将要接收的用户所提供的值。*/
        double res = num1 + num2;
        return res;//表明会将会返回res的值。
    }
}