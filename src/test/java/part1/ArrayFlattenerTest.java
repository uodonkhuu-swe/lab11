package part1;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class ArrayFlattenerTest {
    private ArrayFlattener arrayFlattener;

    @BeforeEach
    void setUp() {
        arrayFlattener = new ArrayFlattener();
    }

    @AfterEach
    void tearDown() {
        arrayFlattener = null;
    }

    @Test
    public void testFlattenArray() {
        int[][] input = {{1,3}, {0}, {4,5,9}};
        int[] expected = {1,3,0,4,5,9};
        int[] actual =  arrayFlattener.flattenArray(input);
        assertArrayEquals(expected, actual);
    }

    @Test
    public void testFlattenArrayNull() {
        int[][] input = null;
        int[] expected = null;
        int[] actual =  arrayFlattener.flattenArray(input);
        assertArrayEquals(expected, actual);
    }
}