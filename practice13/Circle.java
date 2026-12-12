package practice13;

public class Circle extends Shape{
    private double radius; //インスタンス変数

    public Circle(double radius){
        this.radius = radius;
    }

    @Override
    public double area(){
        return radius * radius * 3.14;
    }

    @Override
    public void print(){
        double cirAns = area();
        System.out.println("四角の面積は" + cirAns);
    }
}
