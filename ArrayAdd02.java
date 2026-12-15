/*GitHub12-15*/
import java.util.Scanner;
public class ArrayAdd02 {
    public static void main(String[] args) {
        /*任务：实现数组的可增加元素的功能
               满足要求：询问用户是否继续增加？（y/n）
                        增加那个数字元素？*/
        try(Scanner myScanner = new Scanner(System.in)) {
        double[] nums1 = new double[] {1, 2, 3};
        /*警告！！！这里再设置len值会变麻烦，会容易使len每次循环后更新不及时！
          直接全局用***.length来表示长度更不容易出错！！*/
        do{
        System.out.print("请输入您想添加的数字元素：");
        double x = myScanner.nextDouble();
        double[] nums2 = new double[nums1.length + 1];
        for (int i = 0; i < nums1.length; i ++) {
            nums2[i] = nums1[i];
        }
        //直接把4赋给nums2的最后一个空间
        nums2[nums2.length - 1] = x;
        //nums2用好了，让nums1共享它的数据库：
        nums1 = nums2;
        System.out.println("添加成功！效果如下：=================");
        for (int i = 0; i < nums2.length; i ++) {
            System.out.print(nums1[i] + "\t");
        }
        System.out.println();
        System.out.print("是否想要继续增加数字元素？（y/n）");
        char key = myScanner.next().charAt(0);
        if (key == 'n') {
            break;
        }
        } while(true);
    }
}
}
