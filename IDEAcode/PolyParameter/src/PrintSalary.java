public class PrintSalary {
    public static void main(String[] args) {
        Worker worker1 = new Worker("woker", 6000);
        Manager manager1 = new Manager("manager", 20000, 200000);
        PrintSalary testPrintSalary = new PrintSalary();
        testPrintSalary.showAnnual(worker1);
        testPrintSalary.testWork(worker1);
        testPrintSalary.showAnnual(manager1);
        testPrintSalary.testWork(manager1);
    }

    public void showAnnual(Employee e) {//这里存在一个自动向上转型——一旦有实参被“套进”了该方法的形参列表里，编译器就会自动完成一个(隐藏的)向上转型操作
        System.out.println(e.getAnnual());
    }

    public void testWork(Employee e) {//这里存在一个自动向上转型——一旦有实参被“套进”了该方法的形参列表里，编译器就会自动完成一个(隐藏的)向上转型操作
        if (e instanceof Worker) {
            Worker worker = (Worker) e;
            worker.work();//这里有向下转型和调用方法的两步操作，其实也可以一步到位：((Worker) e).work();
        } else if (e instanceof Manager) {
            Manager manager = (Manager) e;
            manager.manager();//同理，也可以一步完成向下转型与调用方法：((Manager) e).manager();
        }
    }
}
