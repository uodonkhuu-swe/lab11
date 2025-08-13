import part1.ArrayFlattener;

import java.util.Arrays;

public class Main {

    public static void main(String[] args) {
        ArrayFlattener flattener = new ArrayFlattener();
        System.out.printf(Arrays.toString(flattener.flattenArray(new int[][]{{1, 3}, {0}, {4, 5, 9}})));
    }
}
