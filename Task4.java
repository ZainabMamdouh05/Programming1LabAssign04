import java.util.Arrays;

public class Task4 {
	/*
	 * Task 4: Array Rotation (One Position to the Right) Write a program that
	 * rotates the elements of an array one position to the right. In a right
	 * rotation, the last element of the array moves to the first position, and all
	 * other elements shift one position to the right.
	 */

	public static void main(String[] args) {
		int[] arr = { 1, 2, 3, 4, 5 };
		System.out.println("Original: " + Arrays.toString(arr));

		// Right rotation by one position
		int last = arr[arr.length - 1];
		for (int i = arr.length - 1; i > 0; i--) {
			arr[i] = arr[i - 1];
		}
		arr[0] = last;

		System.out.println("After right rotation: " + Arrays.toString(arr));
	}
}
