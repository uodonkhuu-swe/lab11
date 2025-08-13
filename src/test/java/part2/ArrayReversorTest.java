package part2;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import static org.hamcrest.CoreMatchers.equalTo;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.mockito.Mockito.*;

import static org.junit.jupiter.api.Assertions.*;

class ArrayReversorTest {
    private ArrayReversor arrayReversor;
    private final ArrayFlattener arrayFlattener = Mockito.mock(ArrayFlattener.class);

    @BeforeEach
    void setUp() {
        arrayReversor = new ArrayReversor(arrayFlattener);
    }

    @AfterEach
    void tearDown() {
        arrayReversor = null;
    }

    @Test
    public void testReversorArray() {
        int[][] input = {{1,3}, {0}, {4,5,9}};
        int[] expected = {9,5,4,0,3,1};
        when(arrayFlattener.flattenArray(input)).thenReturn(new int[] {1,3,0,4,5,9});
        int[] actual =  arrayReversor.reverseArray(input);

        verify(arrayFlattener, times(1)).flattenArray(input);
        assertThat(actual,equalTo(expected));
    }

    @Test
    public void testReversorArrayNull() {
        int[][] input = null;
        int[] expected = null;
        when(arrayFlattener.flattenArray(input)).thenReturn(null);
        int[] actual =  arrayReversor.reverseArray(input);
        assertThat(actual,equalTo(expected));
    }
}