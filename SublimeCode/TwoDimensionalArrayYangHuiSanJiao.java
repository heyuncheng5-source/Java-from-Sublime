/*GitHub2026-12-18*/
public class TwoDimensionalArrayYangHuiSanJiao {
    public static void main(String[] args) {
        //任务：打印出杨辉三角(10行就够了)！
        int[][] yangHui = new int[10][];
        //接下来给每个元素分配空间：
        for (int i = 0; i < yangHui.length; i ++) {
            yangHui[i] = new int[i + 1];
            //再进行填充
            for (int j = 0; j < yangHui[i].length; j ++) {
                if (j == 0 || j == yangHui[i].length - 1) {
                    yangHui[i][j] = 1;
                } else {
                    yangHui[i][j] = yangHui[i - 1][j] + yangHui[i - 1][j - 1];
                }
            }
        }
        for (int i = 0; i < yangHui.length; i ++) {
            for (int j = 0; j < yangHui[i].length; j ++) {
                System.out.print(yangHui[i][j] + "\t");
        }
        System.out.println();
        }
    }
}