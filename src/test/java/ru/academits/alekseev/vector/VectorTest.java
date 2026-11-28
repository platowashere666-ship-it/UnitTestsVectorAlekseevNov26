package ru.academits.alekseev.vector;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class VectorTest {
    @Test
    void constructor_SizeIsEqualToArrayLength_CreatesVectorWithCorrectComponents() {
        Vector vector = new Vector(3, new double[]{1.0, 2.0, 3.0});

        assertEquals(3, vector.getSize());
        assertEquals(1.0, vector.getComponent(0));
        assertEquals(2.0, vector.getComponent(1));
        assertEquals(3.0, vector.getComponent(2));
    }

    @Test
    void constructor_SizeIsGreaterThanArrayLength_CreatesVectorWithCorrectComponents() {
        Vector vector = new Vector(5, new double[]{1.0, 2.0});

        assertEquals(5, vector.getSize());
        assertEquals(1.0, vector.getComponent(0));
        assertEquals(2.0, vector.getComponent(1));
        assertEquals(0.0, vector.getComponent(2));
        assertEquals(0.0, vector.getComponent(3));
        assertEquals(0.0, vector.getComponent(4));
    }

    @Test
    void constructor_SizeIsLessThanArrayLength_CreatesVectorWithCorrectComponents() {
        Vector vector = new Vector(2, new double[]{1.0, 2.0, 3.0, 4.0});

        assertEquals(2, vector.getSize());
        assertEquals(1.0, vector.getComponent(0));
        assertEquals(2.0, vector.getComponent(1));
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

        assertEquals(3, vector1.getSize());
        assertEquals(5.0, vector1.getComponent(0));
        assertEquals(7.0, vector1.getComponent(1));
        assertEquals(9.0, vector1.getComponent(2));
    }

    @Test
    void add_VectorsOfDifferentSize_AddsComponentsCorrectly() {
        Vector vector1 = new Vector(3, new double[]{1.0, 2.0, 3.0});
        Vector vector2 = new Vector(6, new double[]{4.0, 5.0, 6.0, 8.0, 9.0, 10.0});

        vector1.add(vector2);

        assertEquals(6, vector1.getSize());
        assertEquals(5.0, vector1.getComponent(0));
        assertEquals(7.0, vector1.getComponent(1));
        assertEquals(9.0, vector1.getComponent(2));
        assertEquals(8.0, vector1.getComponent(3));
        assertEquals(9.0, vector1.getComponent(4));
        assertEquals(10.0, vector1.getComponent(5));
    }
}
