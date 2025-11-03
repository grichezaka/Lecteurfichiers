package projet;

public class JsonFileReader extends TxtFileReader {

    @Override
    public void displayContent() {
        System.out.println("Affichage brut du JSON :\n");
        super.displayContent();
    }

    @Override
    protected AbstractFileReader createReader(String filePath) {
        return new JsonFileReader();
    }
}
