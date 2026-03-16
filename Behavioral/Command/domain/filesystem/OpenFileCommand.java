package Behavioral.Command.domain.filesystem;

import Behavioral.Command.core.Command;

public class OpenFileCommand implements Command {
    private FileSystem fileSystem;
    private String fileName;

    public OpenFileCommand(FileSystem fileSystem, String fileName) {
        this.fileSystem = fileSystem;
        this.fileName = fileName;
    }

    public void execute() {
        fileSystem.openFile(fileName);
    }

    public void undo() {
        fileSystem.closeFile(fileName);
    }
}