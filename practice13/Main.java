package practice13;

public class Main {
    public static void main(String[] args) {
        
        Shape rec = new Rectangle(5, 5, 2);
        Shape cir = new Circle(3);

        rec.print();
        cir.print();

        Buy buy = new Buy(200, 3);
        buy.price();
        buy.size();
    }
}
