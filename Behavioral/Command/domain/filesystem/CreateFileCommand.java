package Behavioral.Command.domain.filesystem;

import Behavioral.Command.core.Command;

public class CreateFileCommand implements Command {
    private FileSystem fileSystem;
    private String fileName;

    public CreateFileCommand(FileSystem fileSystem, String fileName) {
        this.fileSystem = fileSystem;
        this.fileName = fileName;
    }

    public void execute() {
        fileSystem.createFile(fileName);
    }

    public void undo() {
        fileSystem.deleteFile(fileName);
    }
}
