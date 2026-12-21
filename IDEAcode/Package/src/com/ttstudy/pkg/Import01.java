package com.ttstudy.pkg;

//import java.util.Scanner; ——这只会引入该包下的Scanner类。
//import java.util.*;——这一个*会直接引入该包下的所有类
//建议：需要哪个类就只导入那个目前所需的类就够了，最好不要直接用*导入包下的所有的类！


import java.util.Arrays;

public class Import01 {
    public static void main(String[] args) {
        int[] arr;
        arr = new int[] {-1, 22, 13, 3};
        Arrays.sort(arr);
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + "\t");
        }
    }
}
