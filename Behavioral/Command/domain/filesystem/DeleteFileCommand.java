package Behavioral.Command.domain.filesystem;

import Behavioral.Command.core.Command;

public class DeleteFileCommand implements Command {
    private FileSystem fileSystem;
    private String fileName;

    public DeleteFileCommand(FileSystem fileSystem, String fileName) {
        this.fileSystem = fileSystem;
        this.fileName = fileName;
    }

    public void execute() {
        fileSystem.deleteFile(fileName);
    }

    public void undo() {
        fileSystem.createFile(fileName);
    }
}