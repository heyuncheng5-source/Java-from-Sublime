/*GitHub12-14*/
import java.util.Scanner;
public class ArrayPractices02 {
    public static void main(String[] args) {
        try(Scanner myScanner = new Scanner(System.in)) {
        //先创建一个新数组（5个空位）：
        double[] scores = new double[5];
        //接收输入的成绩（利用for循环来一个一个接收）：
        for (int i = 0; i < scores.length; i ++) {
            System.out.println("请输入第" + (i + 1) + "个成绩：");
            scores[i] = myScanner.nextDouble();
        }
    System.out.println("输入完毕，结果如下：");
    for (int i = 0; i < scores.length; i ++) {
        System.out.println("第" + (i + 1) + "个成绩为：" + scores[i]);
    }
    }
}
}