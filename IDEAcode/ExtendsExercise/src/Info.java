public class Info {
    public static void main(String[] args) {
        Pc myPC = new Pc("U7", 32, 1024, "ASUS");
        Pad myPad = new Pad("M2", 8, 56, "Apple");
        myPC.printPCdigital();
        System.out.println("==============");
        myPad.printPadDigital();
    }
}
