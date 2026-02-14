import java.util.Arrays;

public class Task3 {
	/*
	 * Task 3: Move Zeros to End Write a program that moves all the zero values in
	 * an array to the end of the array while keeping the original order of the
	 * non-zero elements unchanged.
	 */

	public static void main(String[] args) {
		int[] arr = { 0, 1, 0, 3, 12 };
		int[] result = new int[arr.length];
		int index = 0;

		// Copy non-zero elements first بحيث أن كل رقم لا يساوي صفر يتم نسخه
		for (int i = 0; i < arr.length; i++) {
			if (arr[i] != 0) {
				result[index] = arr[i];
				index++;
			}
		}

		// The rest are already zeros (default value)
		//ما تبقى هو الأصفار أصلًا :)

		System.out.println("Input: " + Arrays.toString(arr));
		System.out.println("Output: " + Arrays.toString(result));
	}
}
