package samplefield;

public class Animal {

    public int age = 50;
    private String type;
    public String name = "test dog";
    
    public void makeSound() {
        System.out.println("animal make sound");
    }
    
    public Animal(){
        
    }
    
    public String getType() {
        return type;
    }
    
    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setType(String type) {
        this.type = type;
    }

    public Animal(int age) {
        this.age = age;
    }
    
    public void setDetails() {
        setType("Doggy");
        System.out.println("name is " + getType() + " and it's " +age+ " yrs old");
    }
    
    
    //polymorphic
    public static void displaySound(Monkey m) {
        System.out.println("Monkey says " + m.makeSound());
    }

    public static void main(String... args) {
//    Dog myDog = new Dog("brown");
    
   
//    myDog.color = "red";
//    myDog.setAge(5);
//    
//    System.out.println("age is: " + myDog.getAge());

//        Animal animal1 = new Dog();
//      Animal animal2 = new Animal(5);
//      System.out.println(animal1.getAge());
//      System.out.println(animal2.getAge());
//        
//      animal1.setDetails();
//      
//      Dog dog = new Dog();
//      dog.makeSound();
      
      
      Monkey test = new Dog();
      Monkey test2 = (Monkey)test;
      System.out.println(test2.eatFood());
      
      //Polymorphic
      displaySound(new Monkey());
      displaySound(new Dog());
      
    }   
    
    
}
