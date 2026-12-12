package practice13;

public class Rectangle extends Shape{
    private double height;
    private double vertical;
    private double width;
    
    public Rectangle (double height, double vertical, double width){
        this.height = height;
        this.vertical = vertical;
        this.width = width;
    }

    @Override

    public double area(){
        return height * vertical * width;
    }

    @Override
    public void print(){
        double recAns = area();
        System.out.println("四角の面積は" + recAns);
    }
}
