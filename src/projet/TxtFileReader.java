package projet;

import java.io.FileInputStream;
import java.io.IOException;

public class TxtFileReader extends AbstractFileReader {

    @Override
    public void readFile(String filePath) {
        try (FileInputStream fis = new FileInputStream(filePath)) {
            StringBuilder sb = new StringBuilder();
            int character;

            while ((character = fis.read()) != -1) {
                if (character == '\n') {
                    lignes.add(sb.toString());
                    sb.setLength(0);
                } else {
                    sb.append((char) character);
                }
            }
            if (sb.length() > 0) {
                lignes.add(sb.toString());
            }
        } catch (IOException e) {
            System.out.println("Erreur de lecture du fichier : " + e.getMessage());
        }
    }

    @Override
    protected AbstractFileReader createReader(String filePath) {
        return new TxtFileReader();
    }
}
