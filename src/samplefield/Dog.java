package samplefield;

public class Dog extends Monkey {

    public String color;
//    private int age;
    public String name = "Dog";
    
//    public Dog(String color) {
//        this.color = color;    
//    }
    
//    public Dog(int age) {
//        super(age);
//    }
//    
//    public Dog() {
//        this(200);
//    }
//    public void setDetails() {
//        setType("mammal");
//        
//        super.setDetails();
////        System.out.println("dog is " + getType()+ " and is " + this.getAge() + " old");
//    }
//    
//    public void makeSound() {
//        System.out.println("dog bark");
//    }

//    private String getType() {
//        // TODO Auto-generated method stub
//        return null;
//    }
//
//    private void setType(String string) {
//        // TODO Auto-generated method stub
//        
//    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

//    public void setAge(int age) {
//        this.age = age;
//    }
    
    public String makeSound() {
        return "awwrayytt";
    }
    
}
