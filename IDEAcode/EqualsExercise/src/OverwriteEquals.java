public class OverwriteEquals {
    public static void main(String[] args) {
        Person tt1 = new Person("tt", 19, '男');
        Person tt2 = new Person("tt", 19, '男');
        System.out.println(tt1.equals(tt2));
    }
}

