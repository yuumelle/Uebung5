package h2;

public class H2_main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int n = 29997;               
        int digits = 5;
        int[] a = new int[9];
        
        int N = n;
        digits=0;

        do {
            digits++;
            N /= 10;
        } while (N > 0);

     
        for (int i = 0; i < digits; i++) {
            a[8 - i] = n % 10;
            n /= 10;
        }

        for (int i = 0; i < a.length; i++) {
            System.out.print(a[i] + " ");
        }
    }
}
