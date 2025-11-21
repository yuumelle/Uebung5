package p1;

public class P1_main {
	public static void main(String[] args) { 
	
		int x = 0;
		// while prüft vort jedem eintreten in die schleife
		// einmal die Bedingung
		
		while (x<=10) {
			x = x+1;
			System.out.println(x);
		}
		// -> Ausgabe 1-11 (inkl.)
		
		// for loop
		for (int i=1; i<=11; i++) {
			System.out.println(i);
		}
		
		// do-while
		int y=0;
		do {
			y++;
			System.out.println(y);
		} while (y<=10);
	}
}
