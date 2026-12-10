package org.example;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.params.provider.Arguments.arguments;

import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

class TriangleParameterizedTest {

    @ParameterizedTest
    @MethodSource("triangleCases")
    void returnsExpectedResultForSides(
            int a, int b, int c, String expected) {
        assertEquals(expected, Main.classifyTriangle(a, b, c));
    }

    private static Stream<Arguments> triangleCases() {
        return Stream.of(
            // Original tests
            arguments(3, 4, 5, "Треугольник прямоугольный."),
            arguments(4, 5, 6, "Треугольник остроугольный."),
            arguments(2, 3, 4, "Треугольник тупоугольный."),
            arguments(1, 2, 3, "Из этих сторон нельзя составить треугольник."),
            arguments(1, 1, 3, "Из этих сторон нельзя составить треугольник."),
            arguments(0, 2, 2, "Стороны должны быть положительными числами."),
            arguments(-1, 2, 2, "Стороны должны быть положительными числами."),

            // Minimum and boundary values
            arguments(1, 1, 1, "Треугольник остроугольный."),
            arguments(1, 1, 2, "Из этих сторон нельзя составить треугольник."),
            arguments(1, 2, 2, "Треугольник остроугольный."),

            // Intermediate values
            arguments(5, 12, 13, "Треугольник прямоугольный."),
            arguments(50, 60, 70, "Треугольник остроугольный."),
            arguments(7, 10, 16, "Треугольник тупоугольный."),

            // Maximum int values and their boundaries
            arguments(Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MAX_VALUE,
                      "Треугольник остроугольный."),
            arguments(1, Integer.MAX_VALUE - 1, Integer.MAX_VALUE,
                      "Из этих сторон нельзя составить треугольник."),
            arguments(2, Integer.MAX_VALUE - 1, Integer.MAX_VALUE,
                      "Треугольник тупоугольный.")
        );
    }
}
