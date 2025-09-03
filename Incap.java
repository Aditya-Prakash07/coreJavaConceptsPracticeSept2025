
class Human{
    private int age;
    private String name;
    private String address;
    public int getAge(){
        return age;
    }
    public void setAge(int age){
        this.age = age;
    }
    public String getName(){
        return name;
    }
    public void setName(String name){
        this.name = name;
    }
    public String getAddress(){
        return address;
    }
    public void setAddress(String address){
        this.address = address;
    }
}

public class Incap {
    public static void main(String[] args) {
        Human human = new Human();
        human.setAge(25);
        human.setName("John");
        human.setAddress("123 Main St");
        System.out.println(human.getAddress());

    }
}
