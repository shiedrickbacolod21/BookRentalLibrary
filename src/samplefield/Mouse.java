package samplefield;

public class Mouse {
    private int numTeeth;
    private int weight;
    
    public Mouse(int numTeeth) {
        //test
        this(numTeeth, 10);
        
    }    

    public Mouse(int numTeeth, int weight) {
        super();
        this.numTeeth = numTeeth;
        this.weight = weight;
    }

    public static void main(String... args) {
        Mouse test = new Mouse(2);
        System.out.println(test.numTeeth);
    }
}





















//public boolean isLeapYear() {
//    // Check if divisible by 400 (leap year)
//    if (this.year % 400 == 0) {
//        return true;
//    }
//    // Check if divisible by 100 (not a leap year)
//    else if (this.year % 100 == 0) {
//        return false;
//    }
//    // Check if divisible by 4 (leap year)
//    else if (this.year % 4 == 0) {
//        return true;
//    }
//    // Otherwise, not a leap year
//    else {
//        return false;
//    }
//}

//public static void main(String[] args) {
//    // Test different years
//    LeapYear year1 = new LeapYear(2024);
//    System.out.println("2024 is a leap year: " + year1.isLeapYear());
//    
//    LeapYear year2 = new LeapYear(1900);
//    System.out.println("1900 is a leap year: " + year2.isLeapYear());
//    
//    LeapYear year3 = new LeapYear(2000);
//    System.out.println("2000 is a leap year: " + year3.isLeapYear());
//    
//    LeapYear year4 = new LeapYear(2023);
//    System.out.println("2023 is a leap year: " + year4.isLeapYear());
//}