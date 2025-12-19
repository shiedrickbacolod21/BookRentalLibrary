package com.apps;

import static org.junit.jupiter.api.Assertions.*;

import java.util.stream.Stream;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
class CalculatorTest {
    
    Calculator calculator = new Calculator();
    
    @BeforeAll
    static void setup() {
        System.out.println("Executing @BeforeAll method");
    }

    @AfterAll
    static void cleanup() {
        System.out.println("Executing @AfterAll method");
    }
    
    @BeforeEach
    void setEach() {
        System.out.println("Executing @BeforeEach method");
    }
    
    @DisplayName("Test 10/2 = 5")
    @Order(3)
    @Test
    void testIntegerDivision_WhenTenIsDividedByTwo_ShouldReturnFive() {
        System.out.println("Running Test 10/2 = 5");
        Calculator calculator = new Calculator();
        int result = calculator.integerDivision(10, 2);
        assertEquals(5, result, () -> "10 / 2 did not produce 5");
    }
    
    @DisplayName("Division by zero")
    @Order(1)
    @Test
    void testIntegerDivision_WhenDividentIsDividedByZero_ShouldThrowArithmeticException() {
        //Arrange
        System.out.println("Running division by zero");
        Calculator calculator = new Calculator();
        int dividend = 4;
        int divisor = 0;
        String expectedExceptionMessage = "/ by zero";
        //Act & Assert
        ArithmeticException actualException = assertThrows(ArithmeticException.class, () -> {
            //Act
            calculator.integerDivision(dividend, divisor);
        }, "Division by zero should have thrown an Arithmetic exception");
        
        //Assert
        assertEquals(expectedExceptionMessage, actualException.getMessage(), "Unexpected exception message");
    }
    
    @DisplayName("Test integer subtraction [minuend, subtrahed, expectedResult]")
    @Order(2)
    @ParameterizedTest
    @MethodSource
    void integerSubtraction(int minuend, int subtrahend, int expectedResult) {
        
        System.out.println("Running Test integer subtraction");
        
        int actualResult = calculator.integerSubtraction(minuend, subtrahend);
        
        assertEquals(expectedResult, actualResult, () -> "minuend - subtrahend did not produce expectedResult");
    }

    private static Stream<Arguments> integerSubtraction() {
        return Stream.of(
                Arguments.of(20, 5, 15)
//                Arguments.of(35, 10, 25)
//                Arguments.of(33, 1, 30)
        );
    }
}
