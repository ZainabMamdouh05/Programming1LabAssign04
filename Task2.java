import java.util.Arrays;

public class Task2 {
	/*
	 * Task 2: Array Intersection : Write a program that finds the common elements
	 * (intersection) between two arrays of integers.
	 */

	public static void main(String[] args) {
		int[] arr1 = { 1, 2, 3, 4, 5 };
		int[] arr2 = { 3, 4, 5, 6, 7 };

		int[] temp = new int[Math.min(arr1.length, arr2.length)];
		int index = 0;

		for (int i = 0; i < arr1.length; i++) {
			for (int j = 0; j < arr2.length; j++) {
				if (arr1[i] == arr2[j]) {
					// Check if already added
					boolean alreadyAdded = false;
					for (int k = 0; k < index; k++) {
						if (temp[k] == arr1[i]) {
							alreadyAdded = true;
							break;
						}
					}
					if (!alreadyAdded) {
						temp[index] = arr1[i];
						index++;
					}
				}
			}
		}

		int[] intersection = new int[index];
		for (int i = 0; i < index; i++) {
			intersection[i] = temp[i];
		}

		System.out.println("Array1: " + Arrays.toString(arr1));
		System.out.println("Array2: " + Arrays.toString(arr2));
		System.out.println("Intersection: " + Arrays.toString(intersection));
	}
}