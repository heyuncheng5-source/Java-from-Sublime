/*GitHub2026-12-18*/
public class TwoDimensionalArrayPractice {
    public static void main(String[] args) {
        /*先来点小菜开开胃：
          任务1：遍历一个二维数组并求出它的和：*/
        double sum1 = 0;
        double[][] nums1 = new double[][] {{4, 6}, {1, 4, 5, 7}, {-2}};
        for (int i = 0; i < nums1.length; i ++) {
            for (int j = 0; j < nums1[i].length; j ++) {
                sum1 += nums1[i][j];
                System.out.print(nums1[i][j] + " ");
            }
        System.out.println();
        }
        System.out.println("总和是：" + sum1);
    }
}