/*GitHub12-15*/
public class ArrayReverse {
    public static void main(String[] args) {
        /*任务：翻转数组的第一种简单的方法
          简单方式：创建一个新的数组利用它来辅助翻转，全程有两个数组*/
        double[] nums1 = new double[] {1, 2, 3, 4, 5, 6};
        int len = nums1.length;
        double[] nums2 = new double[len];
        double temp = 0;
        for (int i = len - 1, j = 0; i >= 0 && j < len; i --, j ++) {
            //把nums1最末尾的数赋给nums2第一个数，实现第一个翻转：
            nums2[j] = nums1[i];//现在nums2就是翻转后的nums1了
        }
    nums1 = nums2;//直接把nums2的数据库共享给nums1，完成nums1的翻转。
    for (int i = 0; i < len; i ++) {
        System.out.print(nums1[i] + "\t");
    }
    }
}