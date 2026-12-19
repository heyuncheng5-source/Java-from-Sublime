/*GitHub2026-12-19PM*/
import java.util.Scanner;
public class RecursionExercise01 {
    public static void main(String[] args) {
        //任务：接收用户输入的一个数x，给出在斐波那契数列中第x个数的值是什么
        try(Scanner myScanner = new Scanner(System.in)) {
            System.out.print("想要查找斐波那契数列中的第几个数？请输入：");
            int x = myScanner.nextInt();
            if (x >= 1) {
            CalculateUtils tool;
            tool = new CalculateUtils();
            int res = tool.fibonacci(x);
            System.out.println("计算完成，第" + x + "个数是：" + res);
        } else {
            System.out.println("非法数据！重启程序后请输入大于等于1的整数！");
        }
    }
}
}

class CalculateUtils {
    public int fibonacci(int x) {
            int res = 0;
            if (x == 1 || x == 2) {
                res = 1;
            } else {
                res = fibonacci(x - 1) + fibonacci(x - 2);
            }
            return res;
    }
}