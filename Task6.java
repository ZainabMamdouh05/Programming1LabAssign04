import java.util.Arrays;

public class Task6 {
	/*
	 * Task 6: Sort Names Alphabetically (Bubble Sort) : Write a program that sorts
	 * a list of names (strings) in alphabetical order using the Bubble Sort
	 * algorithm.
	 */

	public static void main(String[] args) {
		String[] names = { "Sara", "Ali", "Zainab", "Mohammed", "Fatima" };
		System.out.println("Original: " + Arrays.toString(names));

		// Bubble sort for strings
		for (int i = 0; i < names.length - 1; i++) {
			for (int j = 0; j < names.length - 1 - i; j++) {
				if (names[j].compareTo(names[j + 1]) > 0) {
					String temp = names[j];
					names[j] = names[j + 1];
					names[j + 1] = temp;
				}
			}
			System.out.println("After pass " + (i + 1) + ": " + Arrays.toString(names));
		}

		System.out.println("Sorted alphabetically: " + Arrays.toString(names));
	}
}
