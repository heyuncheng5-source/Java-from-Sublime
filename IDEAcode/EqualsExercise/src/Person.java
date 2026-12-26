public class Person {
    private String name;
    private int age;
    private char gender;

    public Person(String name, int age, char gender) {
        this.name = name;
        this.age = age;
        this.gender = gender;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public char getGender() {
        return gender;
    }

    public void setGender(char gender) {
        this.gender = gender;
    }

    //object的equals在比较对象时看的是内存的位置，但我们只想让它看两对象的field是否相同，所以我们需要重写equals方法：
    public boolean equals(Object obj) {
        //如果是同一个对象则直接返回True，若不是就一个一个拆开比较field值是否相同：
        if (this == obj) {
            return true;
        } else {
            //判断是不是一个Person类的:
            if (obj instanceof Person) {
                //为了拿到obj的field与this进行比较，必须向下转型：
                Person person = (Person)obj;
                //接下来的三次比较都要求只比较值，不比较他们在内存中是不是同一个：
                return this.name.equals(person.name) && this.age == person.age && this.gender == person.gender;
            } else {
                //如果obj连Person类都不是，那就没法比了——直接给false：
                return false;
            }
        }
    }
}
