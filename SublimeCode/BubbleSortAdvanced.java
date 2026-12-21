/*GitHub2026-12-16PM*/
public class BubbleSortAdvanced {
    public static void main(String[] args) {
        double[] nums = new double[] {24, 69, 80, 57, 13};
        /*这次不用过多的for循环了，太麻烦，直接外层再套一个for循环用来循环排序！就行！*/
        for (int i = 0; i < nums.length - 1; i ++) {/*i表示排序的次数（同理：一次排序内可能由多次比较(内层循环中的j)来完成！）*/
            for (int j = 0; j < nums.length - 1 - i; j ++) {//j表示某一次排序(外层循环中的i)内发生的比较的次数
                    /*这里的内层循环条件j < nums.length - 1 - i可以这样理解：
                    这里的i不仅仅是排序的次数，也可以同时理解为已经被排好，即已经被移到后面的数值较大的元素的个数！
                    这样内层循环的循环条件中的“ - i”就代表有i个元素已经被排好，无需再次参与比较了。
                    而“ - 1”则是由常识推导：有x个元素，那它们之间就有“x - 1”个间隙，一个间隙代表这里需要一次两两相互比较(j)！
                    由此可得：nums.length - 1表示存在nums.length - 1个间隙，即需要nums.length - 1次比较，
                    nums.length - 1 - i就是除去了已经排好的无需再次比较的元素。至此完成内层循环条件的正向推导*/
                if (nums[j] > nums[j + 1]) {
                    double temp = nums[j];//temp的作用和之前用于实现数组翻转的代码中的一样，都是为保存一个即将被赋值(覆盖、丢失)的值，为之后需要复制这个值的元素所准备
                    nums[j] = nums[j + 1];
                    nums[j + 1] = temp;
                }
            }
            }
            System.out.println("冒泡排序完成！效果如下：=============");
            for (int j = 0; j < nums.length; j ++) {
                System.out.print(nums[j] + "\t");
    }
}
}