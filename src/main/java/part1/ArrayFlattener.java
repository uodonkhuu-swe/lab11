package part1;

import java.util.ArrayList;
import java.util.Arrays;

public class ArrayFlattener {
    public int[] flattenArray(int[][] input) {
        if(input == null || input.length == 0) return null;

        int[] result;
        int size = 0;

        for(int[] arr : input) {
            size += arr.length;
        }

        result = new int[size];

        int i = 0;
        for(int[] arr : input) {
            for(int j : arr) {
                result[i++] = j;
            }
        }

        return result;
    }
}