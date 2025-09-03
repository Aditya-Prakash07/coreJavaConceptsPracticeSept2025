
class A{
    public A(){
        super();
        System.out.println("A's Constructor");
    }
    public A(int x){
        super();
        System.out.println("A's Constructor with parameter: " + x);
    }
}
class B extends A{
    public B(){
        super(5);
        System.out.println("B's Constructor");
    }
    public B(int x){
        this();
        System.out.println("B's Constructor with parameter: " + x);
    }
}


public class ThsKeyword {

    public static void main(String[] args) {
        B obj1 = new B(5);
        
    }
}
