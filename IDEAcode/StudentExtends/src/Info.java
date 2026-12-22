public class Info {
    public static void main(String[] args) {
        Pupil tt = new Pupil();
        tt.name = "tt";
        tt.age = 9;
        tt.setScore(99.5);
        System.out.println(tt.name + "\n" + tt.age + "\n" + tt.getScore());

        System.out.println("\n");

        Graduate tT = new Graduate();
        tT.name = "tT";
        tT.age = 19;
        tT.setScore(100);
        System.out.println(tT.name + "\n" + tT.age + "\n" + tT.getScore());
    }
}
