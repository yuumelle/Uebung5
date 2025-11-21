package h3;

public class H3_main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[][] einheiten = { {50000, 20000, 10000, 5000, 2000, 1000, 500, 200, 100, 50, 20, 10, 5, 2, 1}, new int[15] };

        int input = 627999;   // Beispielwert – kann beliebig geändert werden
        int rest = input;   // Restbetrag, der noch zerlegt werden muss

        // Greedy-Algorithmus: von groß nach klein zerlegen
        for (int i = 0; i < einheiten[0].length; i++) {

            int wert = einheiten[0][i];

            // Wie oft passt der Wert in den Restbetrag?
            int anzahl = rest / wert;

            // Stückzahl speichern
            einheiten[1][i] = anzahl;

            // Restbetrag reduzieren
            rest = rest % wert;
        }

        // Ausgabe

        for (int i = 0; i < einheiten[0].length; i++) {
            if (einheiten[1][i] > 0) {
                System.out.println(einheiten[0][i] + " : " + einheiten[1][i]);
            }
        }
    }

	}


