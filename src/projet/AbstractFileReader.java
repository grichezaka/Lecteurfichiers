package projet;

import java.util.ArrayList;
import java.util.List;

public abstract class AbstractFileReader implements FileReaderInterface {
    protected List<String> lignes = new ArrayList<>();

    @Override
    public void displayContent() {
        for (String ligne : lignes) {
            System.out.println(ligne);
        }
    }

    @Override
    public void displayReversed() {
        for (int i = lignes.size() - 1; i >= 0; i--) {
            System.out.println(lignes.get(i));
        }
    }

    @Override
    public void displayPalindromic() {
        for (String ligne : lignes) {
            System.out.println(new StringBuilder(ligne).reverse().toString());
        }
    }

    @Override
    public boolean compareFiles(String otherFilePath) {
        AbstractFileReader otherReader = createReader(otherFilePath);
        otherReader.readFile(otherFilePath);
        return this.lignes.equals(otherReader.lignes);
    }

    protected abstract AbstractFileReader createReader(String filePath);
}
