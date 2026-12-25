public class Manager extends Employee{
    private double bonus;

    public Manager(String name, double salary, double bonus) {
        super(name, salary);
        this.bonus = bonus;
    }

    public void manager() {
        System.out.println(getName() + "正在管理");
    }

    @Override
    public double getAnnual() {
        return super.getAnnual() + this.bonus * 12;
    }
}
