public class Pc extends Computer{
    private String brand;

    public Pc(String cpu, int memory, int disk, String brand) {
        super(cpu, memory, disk);//父类Computer默认的无参构造器被覆盖，所以用super来指定向我们自定义的三参构造器
        this.brand = brand;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }
    public void printPCdigital() {
        System.out.println(getDetails() + "\n" + getBrand());//这里是需要打印的方法，所以getDetails()必须要有return值，不能是一个void方法
    }
}
