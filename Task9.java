
public class Task9 {
	/*
	 * Task 9: Sum of All Elements (2D Array) Write a program that calculates the
	 * sum of all elements in a 2D array of integers.
	 */

	public static void main(String[] args) {
		int[][] arr = { { 3, 6, 3 }, { 5, 4, 5 }, { 6, 3, 2 } };

		int sum = 0;

		for (int i = 0; i < arr.length; i++) {
			for (int j = 0; j < arr[i].length; j++) {
				sum += arr[i][j];
			}
		}

		// Display the array
		System.out.println("Input array:");
		for (int i = 0; i < arr.length; i++) {
			for (int j = 0; j < arr[i].length; j++) {
				System.out.print(arr[i][j] + " ");
			}
			System.out.println("");
		}

		System.out.println("Sum of all elements: " + sum);
	}
}
