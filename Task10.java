
public class Task10 {
	/*
	 * Task10: Sum of Main Diagonal : Write a program that calculates the sum of the
	 * main (original) diagonal in a square matrix of integers. The main diagonal
	 * consists of elements where the row index equals the column index.
	 */
	public static void main(String[] args) {
		int[][] matrix = { { 1, 2, 3 }, { 4, 5, 6 }, { 7, 8, 9 } };

		int diagonalSum = 0;

		// Sum of main diagonal (where row index = column index)
		for (int i = 0; i < matrix.length; i++) {
			diagonalSum += matrix[i][i];
		}

		// Display the matrix
		System.out.println("Input array:");
		for (int i = 0; i < matrix.length; i++) {
			for (int j = 0; j < matrix[i].length; j++) {
				System.out.print(matrix[i][j] + " ");
			}
			System.out.println("");
		}

		System.out.println("Main diagonal sum: " + diagonalSum);
	}

}
