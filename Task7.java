import java.util.Arrays;

public class Task7 {

	/*
	 * Task 7: Sort in Descending Order (Selection Sort): Write a program that sorts
	 * an array of integers in descending order (largest → smallest) using the
	 * Selection Sort algorithm. In descending selection sort, during each pass you
	 * should select the maximum value from the unsorted part and place it at the
	 * current position.
	 */

	public static void main(String[] args) {
		int[] arr = { 15, 42, 8, 23, 16, 4 };
		System.out.println("Original: " + Arrays.toString(arr));

		for (int i = 0; i < arr.length - 1; i++) {
			// Search for max value
			int maxIndex = i;
			for (int j = i + 1; j < arr.length; j++) {
				if (arr[j] > arr[maxIndex]) {
					maxIndex = j;
				}
			}

			int temp = arr[i];
			arr[i] = arr[maxIndex];
			arr[maxIndex] = temp;
			System.out.println("After pass " + (i + 1) + ": " + Arrays.toString(arr));
		}

		System.out.println("Final sorted array (descending): " + Arrays.toString(arr));
	}
}
