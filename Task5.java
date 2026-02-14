import java.util.Arrays;

public class Task5 {
	/*
	 * Task 5: Leaders in Array Write a program that finds all leaders in an array
	 * of integers. An element is considered a leader if it is greater than all the
	 * elements to its right.
	 */

	public static void main(String[] args) {
		int[] arr = { 16, 17, 4, 3, 5, 2 };
		int[] temp = new int[arr.length];
		int index = 0;

		for (int i = 0; i < arr.length; i++) {
			boolean isLeader = true;
			for (int j = i + 1; j < arr.length; j++) {
				if (arr[i] <= arr[j]) {
					isLeader = false;
					break;
				}
			}
			if (isLeader) {
				temp[index] = arr[i];
				index++;
			}
		}

		int[] leaders = new int[index];
		for (int i = 0; i < index; i++) {
			leaders[i] = temp[i];
		}

		System.out.println("Input: " + Arrays.toString(arr));
		System.out.println("Leaders: " + Arrays.toString(leaders));

	}

}
