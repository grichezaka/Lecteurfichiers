package projet;

public class CsvFileReader extends TxtFileReader {

    @Override
    public void displayContent() {
        System.out.println("Affichage du fichier CSV avec séparateur ',' :\n");
        for (String ligne : lignes) {
            String[] colonnes = ligne.split(",");
            for (String colonne : colonnes) {
                System.out.print(colonne + "\t");
            }
            System.out.println();
        }
    }

    @Override
    protected AbstractFileReader createReader(String filePath) {
        return new CsvFileReader();
    }
}
