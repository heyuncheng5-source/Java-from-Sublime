/*GitHub2026-12-19PM*/
import java.util.Scanner;
public class MethodExercise {
    public static void main(String[] args){
    /*任务：编写一个类，它有一个方法：判断一个数是否为偶数，返回布尔值。*/
    try(Scanner myScanner = new Scanner(System.in)) {
    Test myTest;
    myTest = new Test();
    System.out.print("请输入想要判断的数：");
    int x = myScanner.nextInt();
    // boolean result = myTest.isEven(x);
    // System.out.println("调用方法‘isEven’得出判断结果为：" + result);
    /*也可以优化一下输出：*/
    if (myTest.isEven(x)) {
        System.out.println("通过调用方法‘isEven’判断出该数是偶数");
    } else {
        System.out.println("通过调用方法‘isEven’判断出该数是奇数");
    }
}
}
}
class Test {
    // public boolean myTool(double num1) {
    //     boolean res = true;
    //     if (num1 == 0 || num1 % 2 == 0) {
    //         res = true;
    //     } else {
    //         res = false;
    //     }
    //     return res;
    // }
    /*以上几行代码明显有严重冗余以及不严谨之处，接下来优化代码：*/
    public boolean isEven(int num1) {
      //先尝试使用三元运算符：
      //return num1 % 2 == 0 ? true : false;//可行！
      //其实也可以直接return出boolean值，这样更简洁：
        return num1 % 2 == 0;/*0 % 2本身就是零
                                奇偶数定义在int范围内，无需用double；
                                可以直接在return中返回boolean表达式的结果。*/
    }
}