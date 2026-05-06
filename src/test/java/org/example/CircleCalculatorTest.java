package org.example;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import io.qameta.allure.Step;
import io.qameta.allure.Description;

    public class CircleCalculatorTest {

        @Test
        void testCalculateAreaWithZeroRadius() {
            double result = CircleCalculator.calculateArea(0);
            assertEquals(0, result, 0.0001);
        }

        @Test
        void testCalculateAreaWithPositiveRadius() {
            double result = CircleCalculator.calculateArea(5);
            assertEquals(78.5398, result, 0.0001);
        }

        @Test
        void testCalculateAreaWithNegativeRadius() {
            assertThrows(IllegalArgumentException.class, () -> {
                CircleCalculator.calculateArea(-1);
            });
        }

        @ParameterizedTest
        @CsvSource({
                "0, 0",
                "1, 3.1416",
                "2, 12.5664",
                "3, 28.2743"
        })
        void testCalculateAreaParameterized(double radius, double expected) {
            double result = CircleCalculator.calculateArea(radius);
            assertEquals(expected, result, 0.0001);
        }
    }
