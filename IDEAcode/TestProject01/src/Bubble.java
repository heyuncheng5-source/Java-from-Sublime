public class Bubble {
    public static void main(String[] args) {
        double[] nums;
        nums = new double[] {23, 54, 1, 32, 21};
        BubbleUtils mytool;
        mytool = new BubbleUtils();
        mytool.tool(nums);
    }
}

class BubbleUtils {
    public void tool(double[] nums) {
        for (int i = 0; i < nums.length - 1; i ++) {
            for (int j = 0; j < nums.length - 1 - i; j ++) {
                if (nums[j] > nums[j + 1]) {
                    double temp = nums[j];
                    nums[j] = nums[j + 1];
                    nums[j + 1] = temp;
                }
            }
        }
        for (int i = 0; i < nums.length; i++) {
            System.out.print(nums[i] + " ");
        }
    }
}
