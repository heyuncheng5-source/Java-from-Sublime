/*GitHub12.14*/
public class ArrayExerises1And2 {
    public static void main(String[] args) {
    //任务1：创建一个数组来打印A~Z这26个大写字母
    //新知应用尝试：试试声明一个数组：
    char[] letters;
    //声明后给予这个数组它的内存空间：
    letters = new char[26];
    //用for循环将26个字母一个一个加入这个数组
    for (int i = 0; i < letters.length; i ++) {
        letters[i] = (char)('A' + i);/*'A' + 1就能直接得到B，以此类推……。但是'A' + 1直接得到的是int
        所以要强制转换成char,——用(char)(----)来强转至char*/
    }
    //最后用for循环来依次输出：
    for (int i = 0; i < letters.length; i ++) {
        System.out.print(letters[i] + " ");
    }
    System.out.println();
    System.out.println("任务1已结束，以下为任务2。===================");
    //任务2：求出数组{4，-1，9.999，10，3，-120.57}中的最大值和它的index（索引）
    //先把这个数组弄出来：
    double[] numbers = {4,-1,9.999,10,3,-120.57};
    //先假设最大值max = number[0]
    double max = numbers[0];
    int maxIndex = 0;
    /*用for循环将max与其它数一个一个地比较，仍是max大就无事发生，
      而一旦其它的某个数更大，就把这个更大的数赋值给max*/
      for (int i = 1; i < numbers.length; i ++) {
        if (numbers[i] > max) {
            max = numbers[i];
            maxIndex = i;
        }
      }
System.out.println("最大的数是：" + max + " 它的index为" + maxIndex);
}
}