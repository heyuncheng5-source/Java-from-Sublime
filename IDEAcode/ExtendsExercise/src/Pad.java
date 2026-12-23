public class Pad extends Computer{
    private String color;

    public Pad(String cpu, int memory, int disk, String color) {
        super(cpu, memory, disk);
        this.color = color;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }
    public void printPadDigital() {
        System.out.println(getDetails() + "\n" + color);
    }
}
