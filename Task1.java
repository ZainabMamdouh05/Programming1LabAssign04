import java.util.Arrays;

public class Task1 {


	/* Task 1: Second Largest Number
	 * Write a program that finds the second largest number in a given array of
	 * integers.
	 */

	public static void main(String[] args) {
		int[] arr = { 25, 32, 15, 37 };

		int largest = Integer.MIN_VALUE;
		int secondLargest = Integer.MIN_VALUE;

		for (int i = 0; i < arr.length; i++) {
			if (arr[i] > largest) {
				secondLargest = largest;
				largest = arr[i];
			} else if (arr[i] > secondLargest && arr[i] != largest) {
				secondLargest = arr[i];
			}
		}

		System.out.println("Array: " + Arrays.toString(arr));
		System.out.println("Second largest number: " + secondLargest);
	}
}
