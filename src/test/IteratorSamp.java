package test;
import java.util.ArrayList;
import java.util.Iterator;

public class IteratorSamp {

    public static void main(String[] args) {
          ArrayList<String> names = new ArrayList<>();
          names.add("Alice");
          names.add("Bob");
          names.add("Charlie");
          names.add("Diana");
          
          Iterator<String> it = names.iterator();
          
          System.out.println("list: ");
          while (it.hasNext()) {
              String name = it.next();
              System.out.println(name);
              
              if (name.equals("Bob")) {
                  it.remove();
              }
          }
          
          System.out.println("\n after removing bob: " + names);
    }

}
