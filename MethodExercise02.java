/*GitHub2026-12-19PM*/
import java.util.Scanner;
public class MethodExercise02 {
    public static void main(String[] args) {
        try(Scanner myScanner = new Scanner(System.in)) {
            //任务：根据所接收到的用户输入的“行” “列” “字符”来打印相应的符号组成的图案
            System.out.println("请输入想要的画像的行数：");
            int row = myScanner.nextInt();
            System.out.println("请输入想要的画像的列数：");
            int col = myScanner.nextInt();
            System.out.println("请输入想要用于组成画像的符号：");
            char c = myScanner.next().charAt(0);
            System.out.println("图像创建完成：");
            PatternGenerator myTool;
            myTool = new PatternGenerator();
            myTool.printPattern(row, col, c);
        }
    }
}

class PatternGenerator {
    public void printPattern(int row, int col, char c) {
        for (int i = 1; i <= row; i ++) {
            for (int j = 1; j <= col; j ++) {
                System.out.print(c);
            }
            System.out.println();
        }
    }
}