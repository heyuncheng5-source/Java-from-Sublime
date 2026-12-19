/*GitHub2026-12-19PM*/
import java.util.Scanner;
public class MonkeyRecursionQuestion {
    public static void main(String[] args) {
        /*任务：解决“猴子吃桃”问题：
                猴子每天吃一半的桃子并还会再多吃一个。结果第十天仅剩一个桃子。
                请问第 day 天有多少桃子？*/
        /*思路：day9的桃子：(day10 + 1) *2
                day8的桃子：(day9 + 1) *2
                day………………
                得出规律！：某一天的桃子数量就是它后一天的桃子的数量+1再乘以2！后一天就是day + 1
                即((day + 1) + 1) * 2就是第day天桃子的数量！*/
        try(Scanner myScanner = new Scanner(System.in)) {
            System.out.print("请输入想要查询哪一天的桃子数量？请输入天数：");
            int day = myScanner.nextInt();
            if (day <= 10 && day >= 1) {
                RecursionUtils tool;
                tool = new RecursionUtils();
                int o = tool.restore(day);
                System.out.println("第" + day + "天的桃子有" + o + "个");
            } else {
                System.out.println("非法天数！重启程序后请输入1~10以内的整数天数！");
            }
        }
    }
}

class RecursionUtils {
    public int restore(int day) {
        if (day == 10) {
            return 1;
        } else {
            return (restore(day + 1) + 1) * 2;
        }
    }
}