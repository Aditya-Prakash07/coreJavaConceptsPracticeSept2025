
class A{
    public void method1(){
        System.out.println("method1");
    }
}
class B extends A{
    public void method2(){
        System.out.println("method2");
    }
}
class C extends B{
    public void method3(){
        System.out.println("method3");
    }
    public static void method4(){
        System.out.println("method4");
    }
}



public class Inherit {
    public static void main(String[] args) {
        C obj = new C();
        obj.method1();
        obj.method2();
        obj.method3();
        C.method4();
        
    }
}
