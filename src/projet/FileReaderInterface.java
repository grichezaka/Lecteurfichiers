package projet;

public interface FileReaderInterface {
    void readFile(String filePath);
    void displayContent();
    void displayReversed();
    void displayPalindromic();
    boolean compareFiles(String otherFilePath);
}
