/*GitHub2026-12-18*/
import java.util.Scanner;
public class TwoDimensionalArray02 {
    public static void main(String[] args) {
        /*任务：打印： 1
                      2 2
                      3 3 3
                      ………………————每个元素中的最小元素个数不等！*/
        try(Scanner myScanner = new Scanner(System.in)) {
            System.out.print("请输入想要打印到的数，这将用于用于组建数塔：");
            int goal = myScanner.nextInt();
            //先练习：声明一个二维数组：
            int[][] nums;
            nums = new int[goal][];//只知道它含有三个元素(一维数组)但不确定每个元素中有几个固定数量的元素，所以第二个空里先不写
            //接下来就要为每个一维数组定制它们各自的内部元素个数（空间个数）
            for (int i = 0; i < nums.length; i ++) {
                nums[i] = new int[i + 1];
                for (int j = 0; j < nums[i].length; j ++) {
                    nums[i][j] = i + 1;
                }
            }
            //接着往里头增添相对应的元素就行：
            for (int i = 0; i < nums.length; i ++) {
                for (int j = 0; j < nums[i].length; j ++) {
                    System.out.print(nums[i][j] + "\t");
                }
            System.out.println();
            }
        }
    }
}