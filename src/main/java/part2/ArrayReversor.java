package part2;

import part1.ArrayFlattener;

public class ArrayReversor {
    private ArrayFlattener flattener;

    public ArrayReversor() {
        this.flattener = new ArrayFlattener();
    }

    public int[] reverseArray(int[][] array) {
        if(array == null || array.length == 0) return null;

        int[] arr = flattener.flattenArray(array);
        int[] result = new int[arr.length];


        for (int i = 0; i < arr.length; i++) {
            result[i] = arr[arr.length - i - 1];
        }

        return result;
    }
}
