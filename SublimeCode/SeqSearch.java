/*GitHub2026-12-17*/
import java.util.Scanner;
public class SeqSearch {
    public static void main(String[] args) {
        //任务：实现数组中的顺序查找：
        try(Scanner myScanner = new Scanner(System.in)) {
            String[] names = new String[] {"1", "2", "3", "4", "5"};
            System.out.print("请输入需要查找的名字： ");
            String name = myScanner.next();
            int index = -1;/*作用是判断能否找到目标元素，详解见下~*/
            for (int i = 0; i < names.length; i ++) {
                if (names[i].equals(name)) {
                    System.out.print("已找到该名字：index = " + i);
                    index = i;
                }
            }
            if (index == -1) {
                System.out.print("抱歉，未找到该名字。");//若index一直保持值为-1则说明用于发现目标名字的if并未出发，即没有查找到目标名字。
            }
        }
    }
}