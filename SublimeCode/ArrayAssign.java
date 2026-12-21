public class ArrayAssign {
    public static void main(String[] args) {
    /*数组的复制与普通数据的复制（只是在内存的栈中的表层复制）两者独立的复制方式不同！
    数组的复制直接是内存的堆中的“地址”的复制，两者会相互牵连*/
    //以下为普通的会相互牵连的数组“复制”
    double[] num1 = new double[] {1, 2, 3, 4};
    int len = num1.length;
    double[] num2 = num1;//从此改变num2会同时同步地改变num1
    //接下来是真正的不会彼此牵连的独立的数组复制，即独立数据库
    //就是用for循环遍历num1的数据并逐个复制给num3，这样两者就各自拥有独立的数据库
    double[] num3 = new double[len];//先声明
    for (int i = 0; i < len; i ++) {
        num3[i] = num1[i];
    }
    //接下来测试两者是否真的拥有了独立不相干的数据库
    num3[0] = 10.9978;
    System.out.println("以下为num1的数据库：");
    for (int i = 0; i < len; i ++) {
        System.out.print(num1[i] + "\t");
    }
    System.out.println();
    System.out.println("以下为num3的数据库：");
    for (int i = 0; i < len; i ++) {
        System.out.print(num3[i] + "\t");
    }
}
}