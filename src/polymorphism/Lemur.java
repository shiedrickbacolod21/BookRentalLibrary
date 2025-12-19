package polymorphism;

public class Lemur extends Primate implements HasTail {

    public boolean isTailStripped() {
        return false;
    }
    
    public int age = 10;
    
    public static void main(String[] args) {
        Lemur lemur = new Lemur();
        System.out.println(lemur.age);
        
        HasTail hasTail = lemur;
        System.out.println(hasTail.isTailStripped());
        
        Primate primate = lemur;
        System.out.println(primate.hasHair());
        
        //down casting
        Primate test = new Lemur();
        Lemur test2 = (Lemur)test;
        
        
        
        System.out.println(test2.runWild());

    }

}
