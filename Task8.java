
public class Task8 {

	/*
	 * Task 8: Split and Find Maximum and Minimum Write a program that takes a
	 * string of numbers separated by a slash (/), splits the string, converts the
	 * values to integers, and finds both the maximum and minimum numbers using a
	 * for-each loop.
	 */

	public static void main(String[] args) {
		String input = "45/12/89/23/67/34";
		String[] stringArr = input.split("/");
		int[] numbers = new int[stringArr.length];

		// Convert to integers
		for (int i = 0; i < stringArr.length; i++) {
			numbers[i] = Integer.parseInt(stringArr[i]);
		}

		// Find max and min using for-each loop
		int max = numbers[0];
		int min = numbers[0];

		for (int num : numbers) {
			if (num > max) {
				max = num;
			}
			if (num < min) {
				min = num;
			}
		}

		System.out.println("Input: \"" + input + "\"");
		System.out.println("Maximum number: " + max);
		System.out.println("Minimum number: " + min);
	}
}
