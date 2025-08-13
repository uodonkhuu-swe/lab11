package part2;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ArrayReversorTest {
    private ArrayReversor arrayReversor;


    @BeforeEach
    void setUp() {
        arrayReversor = new ArrayReversor();
    }

    @AfterEach
    void tearDown() {
        arrayReversor = null;
    }

    @Test
    public void testReversorArray() {
        int[][] input = {{1,3}, {0}, {4,5,9}};
        int[] expected = {9,5,4,0,3,1};
        int[] actual =  arrayReversor.reverseArray(input);
        //when(arrayGenerator.generateArray(1, 10)).thenReturn(new int[] {1,2,3,4,5,6,7,8,9,10});
        // todo
        assertArrayEquals(expected, actual);
    }

    @Test
    public void testReversorArrayNull() {
        int[][] input = null;
        int[] expected = null;
        int[] actual =  arrayReversor.reverseArray(input);
        assertArrayEquals(expected, actual);
    }
}