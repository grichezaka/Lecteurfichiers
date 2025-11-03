package projet;

public class FileReaderApp {
    public static void main(String[] args) {
        TxtFileReader lecteur = new TxtFileReader();
        lecteur.readFile("data/a.txt");

        System.out.println("=== Lecture normale ===");
        lecteur.displayContent();

        System.out.println("\n=== Lecture inversée ===");
        lecteur.displayReversed();

        System.out.println("\n=== Lecture palindromique ===");
        lecteur.displayPalindromic();

        System.out.println("\n=== Comparaison a.txt vs b.txt ===");
        boolean isIdentical = lecteur.compareFiles("data/b.txt");
        System.out.println(isIdentical ? "Identiques" : "Différents");
    }
}
