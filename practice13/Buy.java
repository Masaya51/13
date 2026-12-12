package practice13;

public class Buy implements Car , Truck{
    private int a;
    private int b;

    public Buy (int a, int b){
        this.a = a;
        this.b = b;
    }

    @Override
    public void price(){
        int p = a;
        System.out.println("価格は" + p + "$");
    }

    @Override
    public void size(){
        int s = b;
        System.out.println("サイズは" + s + "m");
    }
}
