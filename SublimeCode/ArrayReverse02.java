/*GitHub12-15*/
public class ArrayReverse02 {
    public static void main(String[] args) {
        /*任务：翻转数组的进阶方式
          进阶方式：不依靠第二个新的数组来翻转，全程只保持一个初始数组在自己内部交换位置！*/
        double[] nums = new double[] {1, 2, 3, 4, 5, 6};
        int len = nums.length;
        /*首先：nums[0]和nums[5]做交换：变成{6, 2, 3, 4, 5, 1}
               接下来以此类推…………得出规律！！！
               发现一共要交换3次=len/2。设i为当前发生交换的对象的index。
               且每次交换时，双方分别是：nums[i]与nums[len-1-i]
               用代码实现：*/
        double temp = 0;
        for (int i = 0; i < len / 2;i ++) {
            //先保存初始数组中最后的一个数，防止最后的数先被换掉后初始第一个数应该换的最后一个数的值丢失！！！
            temp = nums[len - 1 - i];
            //先把最后的数换成第一个数：
            nums[len - 1 - i] = nums[i];/*此时初始数组的最后一个数转换完了(被覆盖，丢失了！！！)
                                          此时只有temp能代表它的值——为之后给初始的第一个数的转换作准备！！！*/
            //再把第一个数换成原先保存好的最后一个数（temp）----一开始保存一个temp的作用就在这里显现：
            nums[i] = temp;
        /*实现同样效果的另一个方向：先把第一个数转换成最后一个数：即把应先保存的temp改为第一个数的值
          代码：从16行开始改起：
            temp = nums[i];
            nums[i] = nums[len - 1 - i];
            nums[len - 1 - i] = temp;
            */
        }
    for (int i = 0; i < len; i ++) {
        System.out.print(nums[i] + "\t");
    }
    }
}