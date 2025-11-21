package p3;

public class P3_main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[][] A = { { 1, 2, 3 }, { 4, 5, 6 }, { 7, 8, 9 } };

// a)
		for (int i = 0; i < 3; i++) {
			for (int j = 0; j < 3; j++) {
				A[i][j] += 1;
				System.out.print(A[i][j] + " ");
			}
			System.out.println();
		}
		System.out.println();

//b)
		int summe = 0;
		for (int i = 0; i < A.length; i++) {
			for (int j = 0; j < A[i].length; j++) {
				summe += A[i][j];
			}
		}
		System.out.println("Summe: " + summe);
		System.out.println();

//c)8
		int[][] B = new int[A.length][A[0].length];
		for (int i = 0; i < A.length; i++) {
			for (int j = 0; j < A[i].length; j++) {
				B[j][2 - i] = A[i][j];
			}
		}
//Ausgabe
		for (int i = 0; i < B.length; i++) {
			for (int j = 0; j < B[i].length; j++)
				System.out.print(B[i][j] + " ");
		}
		System.out.println();
	}

}
