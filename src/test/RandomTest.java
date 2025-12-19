package test;

import java.util.Random;
public class RandomTest {

    public static void main(String[] args) {
        Random rand1 = new Random();
        System.out.println("without seed: " + rand1.nextInt(100));
        
        Random rand2 = new Random(50);
        System.out.println("without seed 50: " + rand2.nextInt(100));

        Random rand3 = new Random(50);
        System.out.println("without seed 50 again: " + rand3.nextInt(100));
    }

}


























//package leap;
//
//import org.junit.Test;
//import static org.junit.Assert.assertTrue;
//import static org.junit.Assert.assertFalse;
//
///**
// * JUnit test class for LeapYear
// */
//public class LeapYearTest {
//
//    /**
//     * Test case #1: Year divisible by 400
//     * Expected: true (is a leap year)
//     */
//    @Test
//    public void testDivisibleBy400() {
//        LeapYear year = new LeapYear(2000);
//        assertTrue("Year 2000 should be a leap year", year.isLeapYear());
//    }
//
//    /**
//     * Test case #2: Year divisible by 100 but not 400
//     * Expected: false (not a leap year)
//     */
//    @Test
//    public void testDivisibleBy100ButNot400() {
//        LeapYear year = new LeapYear(1900);
//        assertFalse("Year 1900 should not be a leap year", year.isLeapYear());
//    }
//
//    /**
//     * Test case #3: Year divisible by 4 but not 100
//     * Expected: true (is a leap year)
//     */
//    @Test
//    public void testDivisibleBy4ButNot100() {
//        LeapYear year = new LeapYear(2016);
//        assertTrue("Year 2016 should be a leap year", year.isLeapYear());
//    }
//
//    /**
//     * Test case #4: Year not divisible by 4
//     * Expected: false (not a leap year)
//     */
//    @Test
//    public void testNotDivisibleBy4() {
//        LeapYear year = new LeapYear(2017);
//        assertFalse("Year 2017 should not be a leap year", year.isLeapYear());
//    }
//
//    /**
//     * Test case #5: Random leap year
//     * Expected: true (is a leap year)
//     */
//    @Test
//    public void testRandomLeapYear() {
//        LeapYear year = new LeapYear(2024);
//        assertTrue("Year 2024 should be a leap year", year.isLeapYear());
//    }
//
//    /**
//     * Test case #6: Random non-leap year
//     * Expected: false (not a leap year)
//     */
//    @Test
//    public void testRandomNonLeapYear() {
//        LeapYear year = new LeapYear(2023);
//        assertFalse("Year 2023 should not be a leap year", year.isLeapYear());
//    }
//}













//package leap;
//
//import org.junit.jupiter.api.Test;
//import static org.junit.jupiter.api.Assertions.assertTrue;
//import static org.junit.jupiter.api.Assertions.assertFalse;
//
///**
// * JUnit test class for LeapYear
// */
//public class LeapYearTest {
//
//    /**
//     * Test case #1: Year divisible by 400
//     * Expected: true (is a leap year)
//     */
//    @Test
//    public void testDivisibleBy400() {
//        LeapYear year = new LeapYear(2000);
//        assertTrue(year.isLeapYear(), "Year 2000 should be a leap year");
//    }
//
//    /**
//     * Test case #2: Year divisible by 100 but not 400
//     * Expected: false (not a leap year)
//     */
//    @Test
//    public void testDivisibleBy100ButNot400() {
//        LeapYear year = new LeapYear(1900);
//        assertFalse(year.isLeapYear(), "Year 1900 should not be a leap year");
//    }
//
//    /**
//     * Test case #3: Year divisible by 4 but not 100
//     * Expected: true (is a leap year)
//     */
//    @Test
//    public void testDivisibleBy4ButNot100() {
//        LeapYear year = new LeapYear(2016);
//        assertTrue(year.isLeapYear(), "Year 2016 should be a leap year");
//    }
//
//    /**
//     * Test case #4: Year not divisible by 4
//     * Expected: false (not a leap year)
//     */
//    @Test
//    public void testNotDivisibleBy4() {
//        LeapYear year = new LeapYear(2017);
//        assertFalse(year.isLeapYear(), "Year 2017 should not be a leap year");
//    }
//
//    /**
//     * Test case #5: Random leap year
//     * Expected: true (is a leap year)
//     */
//    @Test
//    public void testRandomLeapYear() {
//        LeapYear year = new LeapYear(2024);
//        assertTrue(year.isLeapYear(), "Year 2024 should be a leap year");
//    }
//
//    /**
//     * Test case #6: Random non-leap year
//     * Expected: false (not a leap year)
//     */
//    @Test
//    public void testRandomNonLeapYear() {
//        LeapYear year = new LeapYear(2023);
//        assertFalse(year.isLeapYear(), "Year 2023 should not be a leap year");
//    }
//}