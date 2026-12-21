/*GitHub12.14*/
import java.util.Scanner;
public class ArrayExerises1And2AndExtension {
    public static void main(String[] args) {
    try(Scanner myScanner = new Scanner(System.in)) {
    //任务1：创建一个数组来打印从A开始X个大写字母
    System.out.print("您想要打印几个从A开始的按顺序的大写字母？请输入个数：");
    int x = myScanner.nextInt();
    //新知应用尝试：试试声明一个数组：
    char[] letters;
    //声明后给予这个数组它的内存空间：
    letters = new char[x];
    //用for循环将26个字母一个一个加入这个数组
    for (int i = 0; i < letters.length; i ++) {
        letters[i] = (char)('A' + i);/*'A' + 1就能直接得到B，以此类推……。但是'A' + 1直接得到的是int
        所以要强制转换成char,——用(char)(----)来强转至char*/
    }
    //最后用for循环来依次输出：
    for (int i = 0; i < letters.length; i ++) {
        System.out.print(letters[i] + " ");
    }
}
}
}