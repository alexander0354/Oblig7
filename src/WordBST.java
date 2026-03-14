import java.io.*;
import java.util.Scanner;
import java.util.Map;
import java.util.TreeMap;

// WordBST: Binært søketre med ord og ordfrekvenser
public class WordBST {
    Map<String, Integer> T = new TreeMap<>();

    // WordBST(): Konstruktør som lager et tomt søketre
    public WordBST() {
    }

    // size(): Antall ord som er lagret i treet
    public int size() {
        return T.size();
    }

    // insert(): Setter inn ny forekomst av et ord
    public void insert(String ord) {
        if (T.containsKey(ord)) {
            Integer count;
            count = T.get(ord);
                count++;
                T.put(ord, count);
                //alt. T.put(ord, T.get(ord) + 1);, men denne var mer lesbar
        } else {
            T.put(ord, 1);
        }
    }

    // Les et ord fra bruker
    public void search(String ord) {
    if (T.containsKey(ord))
            System.out.println(ord + ": " + T.get(ord));
    }

    // print(): Alfabetisk utskrift av hele søketreet. Kaller en
    // rekursiv metode som gjør selve utskriften.
    public void print() {
        for (String key : T.keySet())
            System.out.println(key + ": " + T.get(key));
    }


    // main(): Testprogram
    public static void main(String argv[]) {
        // Leser filnavn fra bruker
        Scanner scan = new Scanner(System.in);
        System.out.print("File? ");
        String fileName = scan.next();

        // Oppretter ordleser og tomt søketre
        WordReader wR = new WordReader(fileName);
        WordBST wBST = new WordBST();

        // Leser alle ordene på filen og legger inn i treet
        String ord = wR.nextWord();
        while (ord != null) {
            wBST.insert(ord);
            ord = wR.nextWord();
        }
        // Skriver ut antall ulike ord som fantes i filen
        System.out.println(wBST.size() + " unique words " +
                "read from file " + fileName);

        // Menyvalg for å teste programmet
        int valg = 0;
        while (valg != 3) {
            System.out.print("\n1:Search, 2:Print, 3:Quit ? ");
            valg = scan.nextInt();
            if (valg == 1) {
                System.out.print("Search for? ");
                ord = scan.next();
                wBST.search(ord.toLowerCase());
            } else if (valg == 2)
                wBST.print();
        }
    }
}