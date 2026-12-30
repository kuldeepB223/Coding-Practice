import java.util.Arrays;

/**
 * Module 03: 1D/2D/Jagged Arrays, Arrays Utilities, and Copying.
 */
public class ArraysDemo {
    public static void main(String[] args) {
        System.out.println("=== 1. 1D Arrays & java.util.Arrays ===");
        int[] nums = {42, 7, 19, 3, 25};
        System.out.println("Original : " + Arrays.toString(nums));

        int[] copy = Arrays.copyOf(nums, nums.length);
        Arrays.sort(copy);
        System.out.println("Sorted   : " + Arrays.toString(copy));
        System.out.println("Index of 19 in sorted: " + Arrays.binarySearch(copy, 19));
        System.out.println("nums equals copy? " + Arrays.equals(nums, copy));

        System.out.println("\n=== 2. 2D & Jagged Arrays ===");
        int[][] triangle = new int[4][];
        for (int r = 0; r < triangle.length; r++) {
            triangle[r] = new int[r + 1];
            Arrays.fill(triangle[r], r + 1);
        }
        System.out.println("Jagged array: " + Arrays.deepToString(triangle));

        System.out.println("\n=== 3. Shallow Copy Gotcha on 2D Arrays ===");
        int[][] matrix = {{1, 2}, {3, 4}};
        int[][] shallow = matrix.clone(); // copies OUTER references only!
        shallow[0][0] = 999;
        System.out.println("matrix[0][0] changed too! -> " + matrix[0][0]);

        // True deep copy for 2D primitive arrays
        int[][] deep = new int[matrix.length][];
        for (int i = 0; i < matrix.length; i++) {
            deep[i] = Arrays.copyOf(matrix[i], matrix[i].length);
        }
        deep[0][0] = 123;
        System.out.println("After deep copy edit: matrix[0][0]=" + matrix[0][0] + ", deep[0][0]=" + deep[0][0]);

        System.out.println("\n=== 4. Matrix Transpose Example ===");
        int[][] rect = {{1, 2, 3}, {4, 5, 6}};
        int rows = rect.length, cols = rect[0].length;
        int[][] transposed = new int[cols][rows];
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                transposed[c][r] = rect[r][c];
            }
        }
        System.out.println("Original   : " + Arrays.deepToString(rect));
        System.out.println("Transposed : " + Arrays.deepToString(transposed));
    }
}
