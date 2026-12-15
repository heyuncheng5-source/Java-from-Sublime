/*GitHub12-15*/
public class ArrayAdd {
    public static void main(String[] args) {
        //任务：实现数组的可增加元素的功能(先从增加一个元素开始练手)
        double[] nums1 = new double[] {1, 2, 3};
        int len = nums1.length;
        double[] nums2 = new double[len + 1];
        for (int i = 0; i < len; i ++) {
            nums2[i] = nums1[i];
        }
        //直接把4赋给nums2的最后一个空间
        nums2[nums2.length - 1] = 4;
        //nums2用好了，让nums1共享它的数据库：
        nums1 = nums2;
        for (int i = 0; i < len + 1; i ++) {
            System.out.print(nums1[i] + "\t");
        }
    }
}