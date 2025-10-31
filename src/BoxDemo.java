public class BoxDemo {
    public static void main(String[] args) {
        Box <Integer> b1 = new Box<>();
        System.out.println("B1 = " + b1);

        Box <String> b2 = new Box<>("Java");
        System.out.println("B2 =  " + b2);




    }
}
