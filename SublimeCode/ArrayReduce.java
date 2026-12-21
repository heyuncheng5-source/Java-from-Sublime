/*GitHub12-15*/
/*任务：实现数组的元素缩减功能，且询问用户是否按序从后往前继续缩减。
        并在只剩最后一个元素时提醒用户不可再缩减了。*/
import java.util.Scanner;
public class ArrayReduce {
    public static void main(String[] args) {
        try(Scanner myScanner = new Scanner(System.in)){
            double[] nums1 = new double[] {1, 2, 3, 4, 5, 6, 7, 8};
            do{
                double[] nums2 = new double[nums1.length - 1];
                for (int i = 0; i < nums1.length - 1; i ++) {
                    nums2[i] = nums1[i];
                }
                nums1 = nums2;
                System.out.println("缩减成功！效果如下：==============");
                for (int i = 0; i < nums1.length; i ++) {
                    System.out.print(nums1[i] + "\t");
                }
                System.out.println();
                if (nums1.length == 1) {
                    System.out.println("仅剩最后一个元素了，不可再缩减！");
                    break;
                }
                System.out.print("是否需要继续缩减？（y/n）");
                char key = myScanner.next().charAt(0);
                if (key == 'n') {
                    break;
                }
            } while (true);
        }
    }
}
