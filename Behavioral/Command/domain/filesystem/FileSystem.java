package Behavioral.Command.domain.filesystem;

public class FileSystem {
    void createFile(String fileName) {
        System.out.println("Creating file: " + fileName);
    }

    void openFile(String fileName) {
        System.out.println("Opening file: " + fileName);
    }

    void closeFile(String fileName) {
        System.out.println("Closing file: " + fileName);
    }

    void deleteFile(String fileName) {
        System.out.println("Deleting file: " + fileName);
    }
}
