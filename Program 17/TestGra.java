import Graphics.area;

public class TestGra {
    public static void main(String[] args) {

        area g = new area();

        System.out.println("Area of Rectangle: " + g.rect(4, 5));
        System.out.println("Area of Triangle: " + g.tria(3, 4.5));
        System.out.println("Area of Square: " + g.squ(5));
        System.out.println("Area of Circle: " + g.cir(4.5));
    }
}
