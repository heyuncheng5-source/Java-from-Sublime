public class Student extends Person {
    private double score;

    public Student(String name, int age, double score) {
        super(name, age);
        this.score = score;
    }

    public double getScore() {
        return score;
    }

    public void setScore(double score) {
        this.score = score;
    }

    public void study() {
        System.out.println(getName() + "正在学习多态数组的应用");
    }

    @Override
    public String printInfo() {
        return super.printInfo() + "\n" + this.score;
    }
}
