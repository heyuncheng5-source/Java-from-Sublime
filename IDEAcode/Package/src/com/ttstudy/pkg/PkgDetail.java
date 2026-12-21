//一个类中最多只能有一个package；
//package的作用是声明当前类所在的包，所以它必须位于class语句(类定义)的上方：
package com.ttstudy.pkg;//也应该位于类导入的的代码的上方：
//以下两行代码为——类导入：
import java.util.Scanner;//import语句(类导入)应该位于package的下方、类定义的上方。并且import语句没有数量限制:
import java.util.Arrays;
//以下为——类定义：
public class PkgDetail {
    public static void main(String[] args) {
        try(Scanner scanner = new Scanner(System.in)) {
            int[] arr;
            arr = new int[] {1, -1};
            Arrays.sort(arr);
            for (int i = 0; i < arr.length; i++) {
                System.out.print(arr[i] + "\t");
            }
        }
    }
}
