package ru.academits.alekseev.vector;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class VectorTest {
    @Test
    public void getSize_ConstructorWithSizeAndArray_ReturnsCorrectSize() {
        Vector vector = new Vector(5, new double[]{1, 2, 3});
        assertEquals(5, vector.getSize());
    }

    @Test
    public void getSize_MethodWithVectorSum_ReturnsCorrectSize() {
        Vector vector1 = new Vector(5, new double[]{1, 2, 3});
        Vector vector2 = new Vector(10, new double[]{1, 2, 3, 34, 78, 90, 37});

        int expectedSize = Math.max(vector1.getSize(), vector2.getSize());
        vector1.add(vector2);

        assertEquals(expectedSize, vector1.getSize());
    }
}
