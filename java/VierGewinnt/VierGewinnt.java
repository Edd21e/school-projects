import java.util.Arrays;
import java.util.Scanner;

public class VierGewinnt {
    public static void main(String[] args) {
        Scanner eingabe = new Scanner(System.in);
        Spielbrett brett = new Spielbrett();
        char spieler = 'X';

        brett.anzeigen();
        while (true) {
            System.out.print("Spieler " + spieler + ", Spalte (1-7): ");
            if (!eingabe.hasNext()) {
                return;
            }
            if (!eingabe.hasNextInt()) {
                eingabe.next();
                System.out.println("Bitte eine ganze Zahl eingeben.");
                continue;
            }

            int nummer = eingabe.nextInt();
            if (nummer < 1 || nummer > 7) {
                System.out.println("Bitte eine Spalte von 1 bis 7 wählen.");
                continue;
            }

            int spalte = nummer - 1;
            int zeile = brett.einwerfen(spalte, spieler);
            if (zeile == -1) {
                System.out.println("Diese Spalte ist voll.");
                continue;
            }

            brett.anzeigen();
            if (brett.hatGewonnen(zeile, spalte)) {
                System.out.println("Spieler " + spieler + " gewinnt!");
                return;
            }
            if (brett.istVoll()) {
                System.out.println("Unentschieden!");
                return;
            }

            spieler = (spieler == 'X') ? 'O' : 'X';
        }
    }
}

class Spielbrett {
    private final char[][] feld = new char[6][7];

    public Spielbrett() {
        for (char[] zeile : feld) {
            Arrays.fill(zeile, '.');
        }
    }

    public void anzeigen() {
        System.out.println("1 2 3 4 5 6 7");
        for (char[] zeile : feld) {
            for (char stein : zeile) {
                System.out.print(stein + " ");
            }
            System.out.println();
        }
    }

    public int einwerfen(int spalte, char spieler) {
        for (int zeile = feld.length - 1; zeile >= 0; zeile--) {
            if (feld[zeile][spalte] == '.') {
                feld[zeile][spalte] = spieler;
                return zeile;
            }
        }
        return -1;
    }

    public boolean istVoll() {
        for (char stein : feld[0]) {
            if (stein == '.') {
                return false;
            }
        }
        return true;
    }

    public boolean hatGewonnen(int zeile, int spalte) {
        return vierInReihe(zeile, spalte, 0, 1)
            || vierInReihe(zeile, spalte, 1, 0)
            || vierInReihe(zeile, spalte, 1, 1)
            || vierInReihe(zeile, spalte, 1, -1);
    }

    private boolean vierInReihe(int zeile, int spalte, int dz, int ds) {
        return 1 + zaehlen(zeile, spalte, dz, ds)
                 + zaehlen(zeile, spalte, -dz, -ds) >= 4;
    }

    private int zaehlen(int zeile, int spalte, int dz, int ds) {
        char stein = feld[zeile][spalte];
        int z = zeile + dz;
        int s = spalte + ds;
        int anzahl = 0;

        while (z >= 0 && z < feld.length && s >= 0 && s < feld[0].length
                && feld[z][s] == stein) {
            anzahl++;
            z += dz;
            s += ds;
        }
        return anzahl;
    }
}
