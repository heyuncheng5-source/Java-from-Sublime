public class PrintInfo {
    public static void main(String[] args) {
        //任务：利用多态数组来精确打印不同对象的共有的身份属性以及个体之间各自特有的状态(特有方法)
        Person[] persons;//声明一个多态数组
        persons = new Person[4];//创建长度为4的Person数组（多态数组），元素初始为null，用于存放Student和Teacher对象
        persons[0] = new Student("tt", 19, 100);
        persons[1] = new Student("tFox", 18, 100);
        persons[2] = new Teacher("t1", 28, 20000);
        persons[3] = new Teacher("t2", 30, 25000);
        //依次调用他们各自的printInfo方法和特有状态：
        for (int i = 0; i < persons.length; i++) {
            System.out.println(persons[i].printInfo());
            if (persons[i] instanceof Student) {
                //要求使可以调用子类的特有方法-向下转型：
                Student student = (Student) persons[i];
                student.study();
            } else {
                //同理：向下转型：
                Teacher teacher = (Teacher) persons[i];
                teacher.teach();
            }
            System.out.println("========================");
        }
    }
}
