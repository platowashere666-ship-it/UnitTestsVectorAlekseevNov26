package ru.academits.alekseev.vector;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.function.Executable;

import java.util.stream.IntStream;

import static org.junit.jupiter.api.Assertions.*;

class VectorTest {
    private static final double DELTA = 1e-10;

    private static void assertVectorEquals(Vector vector, int expectedSize, double... expectedComponents) {
        assertEquals(expectedSize, vector.getSize(), "Неверный размер вектора");
        assertEquals(expectedSize, expectedComponents.length, "Длина expectedComponents не совпадает с expectedSize");

        assertAll(IntStream.range(0, expectedSize)
                .mapToObj(i -> (Executable) () ->
                        assertEquals(expectedComponents[i], vector.getComponent(i), DELTA,
                                "Неверная компонента с индексом: " + i))
                .toArray(Executable[]::new));
    }

    @Test
    void constructor_SizeIsEqualToArrayLength_CreatesVectorWithCorrectComponents() {
        Vector vector = new Vector(3, new double[]{1.0, 2.0, 3.0});

        assertVectorEquals(vector, 3, 1.0, 2.0, 3.0);
    }

    @Test
    void constructor_SizeIsGreaterThanArrayLength_CreatesVectorWithCorrectComponents() {
        Vector vector = new Vector(5, new double[]{1.0, 2.0});

        assertVectorEquals(vector, 5, 1.0, 2.0, 0.0, 0.0, 0.0);
    }

    @Test
    void constructor_SizeIsLessThanArrayLength_CreatesVectorWithCorrectComponents() {
        Vector vector = new Vector(2, new double[]{1.0, 2.0, 3.0, 4.0});

        assertVectorEquals(vector, 2, 1.0, 2.0);
    }

    @Test
    void constructor_SizeIsZero_ThrowsIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () -> new Vector(0, new double[]{1.0, 2.0}));
    }

    @Test
    void constructor_SizeIsNegative_ThrowsIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () -> new Vector(-5, new double[]{1.0, 2.0}));
    }

    @Test
    void constructor_ComponentsIsNull_ThrowsNullPointerException() {
        assertThrows(NullPointerException.class, () -> new Vector(4, null));
    }

    @Test
    void add_VectorsOfEqualSize_AddsComponentsCorrectly() {
        Vector vector1 = new Vector(3, new double[]{1.0, 2.0, 3.0});
        Vector vector2 = new Vector(3, new double[]{4.0, 5.0, 6.0});

        vector1.add(vector2);

        assertVectorEquals(vector1, 3, 5.0, 7.0, 9.0);
    }

    @Test
    void add_FirstVectorSmaller_AddsComponentsCorrectly() {
        Vector vector1 = new Vector(3, new double[]{1.0, 2.0, 3.0});
        Vector vector2 = new Vector(6, new double[]{4.0, 5.0, 6.0, 8.0, 9.0, 10.0});

        vector1.add(vector2);

        assertVectorEquals(vector1, 6, 5.0, 7.0, 9.0, 8.0, 9.0, 10.0);
    }

    @Test
    void add_FirstVectorLarger_AddsComponentsCorrectly() {
        Vector vector1 = new Vector(3, new double[]{1.0, 2.0, 3.0});
        Vector vector2 = new Vector(2, new double[]{3.0, 4.0});

        vector1.add(vector2);

        assertVectorEquals(vector1, 3, 4.0, 6.0, 3.0);
    }
}
