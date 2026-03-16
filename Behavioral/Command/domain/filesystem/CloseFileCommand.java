package Behavioral.Command.domain.filesystem;

import Behavioral.Command.core.Command;

public class CloseFileCommand implements Command {
    private FileSystem fileSystem;
    private String fileName;

    public CloseFileCommand(FileSystem fileSystem, String fileName) {
        this.fileSystem = fileSystem;
        this.fileName = fileName;
    }

    public void execute() {
        fileSystem.closeFile(fileName);
    }

    public void undo() {
        fileSystem.openFile(fileName);
    }
}