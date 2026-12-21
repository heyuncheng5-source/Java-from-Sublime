/*GitHub12-14*/
public class ArrayPractices{
    public static void main(String[] args) {
        double[] number = {34, 45.45, 4, 76, 34, 57};
        double sum = 0;
        for (int i = 0; i < 6; i ++) {
            double x = number[i];
            System.out.println("第" + (i + 1)+ "个数是：" + x);
            sum += x;
        }
    System.out.println("==========计算完毕==========");
    System.out.println("总数是：" + sum);
    }
}
