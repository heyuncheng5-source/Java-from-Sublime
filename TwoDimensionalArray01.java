/*GitHub2026-12-17*/
public class TwoDimensionalArray01 {
    public static void main(String[] args) {
         //任务：打印出：0 0 0 0 0
        //              0 0 1 0 0
        //              0 1 1 1 0
        //              1 1 1 1 1
        int[][] nums = new int[][] { {0, 0, 0, 0, 0}, {0, 0, 1, 0, 0}, {0, 1, 1, 1, 0}, {1, 1, 1, 1, 1} };
                                    /*由此可见，二维数组的元素就是几个一维数组。且每个一维数组中会有它们各自的元素*/
        for (int i = 0; i < nums.length; i ++) {/*这里的i代表二维数组中的元素(就是一个个的一维数组)的index*/
            for (int j = 0; j < nums[i].length; j ++) {/*这里的j就是——作为二维数组的元素的一维数组中的元素的index*/
                System.out.print(nums[i][j] + " ");
            }
                System.out.println();
        }
    }
}