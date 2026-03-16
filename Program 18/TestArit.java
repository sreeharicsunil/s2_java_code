import Arithmetic.*;

public class TestArit {
    public static void main(String[] args) {

        oprtn obj = new oprtn();

        System.out.println("Addition: " + obj.add(45, 4));
        System.out.println("Subtraction: " + obj.sub(34, 18));
        System.out.println("Multiplication: " + obj.mult(9, 4));
        System.out.println("Division: " + obj.div(45, 4));
        System.out.println("Remainder: " + obj.rem(45, 10));
    }
}
