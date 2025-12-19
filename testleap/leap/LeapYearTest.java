package leap;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;


@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
class LeapYearTest {
    
    @DisplayName("Divisible By 400")
    @Order(1)
    @Test
    void testLeapYear_DivisibleBy400_ShouldReturnTrue() {
        System.out.println("Running Test Divisible By 400");
        LeapYear year1 = new LeapYear(2000);
        boolean result = true;
        boolean leapTest = year1.isLeapYear();
        assertEquals(result, leapTest, () -> "Year 2000 is a leap year");
    }
    
    @DisplayName("Divisible By 100 But Not 400")
    @Order(2)
    @Test
    void testLeapYear_DivisibleBy100ButNot400_ShouldReturnFalse() {
        System.out.println("Running Test Divisible By 100 But Not 400");
        LeapYear year2 = new LeapYear(1900);
        boolean result = false;
        boolean leapTest = year2.isLeapYear();
        assertEquals(result, leapTest, () -> "Year 1900 is not a leap year");
    }
    
    @DisplayName("Divisible By 4 But Not 100")
    @Order(3)
    @Test
    void testLeapYearDivisibleBy4ButNot100_ShouldReturnTrue() {
        System.out.println("Running Test Divisible By 4 But Not 100");
        LeapYear year3 = new LeapYear(2016);
        boolean result = true;
        boolean leapTest = year3.isLeapYear();
        assertEquals(result, leapTest, () -> "Year 2016 is a leap year");
    }
    
    @DisplayName("Divisible By 4")
    @Order(4)
    @Test
    void testLeapYear_NotDivisibleBy4_ShouldReturnFalse() {
        System.out.println("Running Test Not Divisible By 4");
        LeapYear year4 = new LeapYear(2017);
        boolean result = false;
        boolean leapTest = year4.isLeapYear();
        assertEquals(result, leapTest, () -> "Year 2017 is not a leap year");
    }
    
    @DisplayName("Random Leap Year")
    @Order(5)
    @Test
    void testLeapYear_RandomLeapYear_ShouldReturnTrue() {
        System.out.println("Running Test Random Leap Year");
        LeapYear year5 = new LeapYear(2024);
        boolean result = true;
        boolean leapTest = year5.isLeapYear();
        assertEquals(result, leapTest, () -> "Year 2024 is a leap year");
    }
   
    @DisplayName("Random Non-Leap Year")
    @Order(6)
    @Test
    void testLeapYear_RandomNonLeapYear_ShouldReturnFalse() {
        System.out.println("Running Test Random Non-Leap Year");
        LeapYear year6 = new LeapYear(2023);
        boolean result = false;
        boolean leapTest = year6.isLeapYear();
        assertEquals(result, leapTest, () -> "Year 2023 is not a leap year");
    }
    
    @DisplayName("Main Function")
    @Test
    void testMain_ReturnVoid() {
        LeapYear.main(null);
    }

}
