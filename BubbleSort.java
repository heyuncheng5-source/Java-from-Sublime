/*GitHub2026-12-16PM*/
public class BubbleSort {
    public static void main(String[] args) {
        /*任务：用基本但稍显麻烦的普通方式实现冒泡排序
               以数组{24, 69, 80, 57, 13}为例。*/
        double[] nums = new double[] {24, 69, 80, 57, 13};
        /*思路：实现冒泡排序总共分为4次排序，且一次排序中可能会进行多次比较！
                比较方式即若前一个元素比后一个元素大，那两者就互换位置
               1.第一次排序实现目标：将数组中最大的一个数排到末尾！
                 其中：第一次比较得出：{24, 69, 80, 57, 13}
                       第二次比较得出：{24, 69, 80, 57, 13}
                       第三次比较得出：{24, 69, 57, 80, 13}
                       第四次比较得出：{24, 69, 57, 13, 80}——成功将最大的45排到了最后一位！
                       还发现完成第一次排序需要进行4次比较
        那接下来就先用代码实现第一次排序：*/
        for (int i = 0; i < 4; i ++) {
            if (nums[i] > nums[i + 1]) {
                double temp = nums[i];//temp的作用和之前用于实现数组翻转的代码中的一样，都是为保存一个即将被赋值(覆盖、丢失)的值，为之后需要复制这个值的元素所准备
                nums[i] = nums[i + 1];
                nums[i + 1] = temp;
            }
        }
        System.out.println("第一次排序完成！效果如下：=============");
        for (int i = 0; i < nums.length; i ++) {
            System.out.print(nums[i] + "\t");
        }
        /*接下来就是第二次排序，目标：将第二大的元素弄到倒数第二个位置上
          其中：第一次比较得出：{24, 69, 57, 13, 80}
                第二次比较得出：{24, 57, 69, 13, 80}
                第三次比较得出：{24, 57, 13, 69, 80}——成功把第二大的69排到了倒数第二位！
                发现完成第二次排序需要进行3次比较
        老规矩思路理清后上代码来实现：*/
        for (int i = 0; i < 3; i ++) {
            if (nums[i] > nums[i + 1]) {
                double temp = nums[i];
                nums[i] = nums[i + 1];
                nums[i + 1] = temp;
            }
        }
        System.out.println("\n第二次排序完成！效果如下：=============");
        for (int i = 0; i < nums.length; i ++) {
            System.out.print(nums[i] + "\t");
        }
        /*接下来就是第三次排序，目标：将第二大的元素弄到倒数第三个位置上
          其中：第一次比较得出：{24, 57, 13, 69, 80}
                第二次比较得出：{24, 13, 57, 69, 80}——成功把第三大的57排到了倒数第三位！
                发现完成第三次排序需要进行2次比较
        依旧思路理清后代码来实现：*/
        for (int i = 0; i < 2; i ++) {
            if (nums[i] > nums[i + 1]) {
                double temp = nums[i];
                nums[i] = nums[i + 1];
                nums[i + 1] = temp;
            }
        }
        System.out.println("\n第三次排序完成！效果如下：=============");
        for (int i = 0; i < nums.length; i ++) {
            System.out.print(nums[i] + "\t");
        }
        /*接下来就是最后的第四次排序，目标：将第四大的元素弄到倒数第四个位置上
          其中：第一次比较就能直接得出：{13, 24, 57, 69, 80}——成功把第四大的24排到了倒数第四位！
                发现完成第四次排序仅需1次比较
        思路理清后代码来实现：*/
        for (int i = 0; i < 1; i ++) {
            if (nums[i] > nums[i + 1]) {
                double temp = nums[i];
                nums[i] = nums[i + 1];
                nums[i + 1] = temp;
            }
        }
        System.out.println("\n第四次排序完成！效果如下：=============");
        for (int i = 0; i < nums.length; i ++) {
            System.out.print(nums[i] + "\t");
        }
        System.out.println("\n至此共耗费四次排序，冒泡排序完成了。");
    }
}