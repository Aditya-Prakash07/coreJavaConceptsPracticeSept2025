
class Mobile{
    static String brand;
    String model;
    int price;

    //static block is used to initialize static variables
    static
    {
        brand = "apple";
        System.out.println("Static block called");
    }
    public Mobile(){
     
        model = "iPhone 13";
        price = 799;
        System.out.println("Constructor called");
    }
    // We can use static variables inside static method 
    public static void staticMethod(){
        System.out.println("Static method called");
    }
    // We cannot use non-static variables inside static method
    public static void staticMethod2(Mobile obj){
        System.out.println("Static method 2 called : this is the indierect way to use instance variable in static method");
        System.out.println(obj.model + " " + obj.price + " " + brand);
    }
   public void instanceMethod(){
       System.out.println("Instance method called");
   }
}

public class Demo5 {
    public static void main(String[] args) {
        Mobile obj1 = new Mobile();
        obj1.brand = "Apple";
        obj1.model = "iPhone 13";
        obj1.price = 799;
        Mobile obj2 = new Mobile();


        // Load the Mobile class without creating an instance
        try{
            Class.forName("Mobile");
        }catch(ClassNotFoundException e){
            e.printStackTrace();
        }

        Mobile.staticMethod();
        // Mobile.instanceMethod(); // This line will cause a compilation error
        Mobile.staticMethod2(obj1);
    }
}
