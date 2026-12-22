//父类：
public class Student {
    //共同属性：
    public String name;
    public int age;
    private double score;

    public void setScore(double score) {
        this.score = score;
    }

    public double getScore() {
        return score;
    }

    //共同方法：
    public void showinfo() {
        System.out.println("学生：" + name + "\n" + "年龄：" + age + "\n" + "成绩：" + score);
    }
}
