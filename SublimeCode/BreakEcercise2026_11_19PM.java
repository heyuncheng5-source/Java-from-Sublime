/*GitHub12-14*/
import java.util.Scanner;
public class BreakEcercise2026_11_19PM {
    public static void main(String[] args) {
        /*要求：输入起始数、终止数和要求数，记录并打印当数字之和大于等于要求数时的当前数
          思路：
          1.化繁为简：先用for写出1~100的累加
                     再用if写出当累积达到要求时的措施——记录最后加上的数并用break打断循环！
          2.先死后活：先写出1~100,要求数是20的情况，再引入Scanner用来替换相关变量（共需3个）*/
        Scanner myScanner = new Scanner(System.in);
        System.out.println("请输入起始数：");
        int sta = myScanner.nextInt();
        System.out.println("请输入终止数：");
        int end = myScanner.nextInt();
        System.out.println("请输入要求数：");
        int stop = myScanner.nextInt();
        int n = 0;//用一个新变量来准备记录达到目标时的i的值！！！
        int sum = 0;//设置累积量归零
        for(int i = sta; i <= end; i ++) {
            sum += i;
            if(sum >= stop) {
                System.out.println("=========================================");
                System.out.println("第一次累积等于或超过" + stop + "了");//另解：("第一次累积等于或超过" + stop + "了,最后累加上的数是" + i);
                n = i;//记录达到目标时的i的值！！！
                break;
            }
        }
    System.out.println("最后累加上的数是" + n);
    }
}