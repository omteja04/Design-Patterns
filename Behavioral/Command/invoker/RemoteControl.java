package Behavioral.Command.invoker;

import Behavioral.Command.core.Command;

public class RemoteControl {
    private Command onCommand;
    private Command offCommand;
    private Command dimCommand;
    private Command brightCommand;

    public RemoteControl(Command onCommand, Command offCommand, Command dimCommand, Command brightCommand) {
        this.onCommand = onCommand;
        this.offCommand = offCommand;
        this.dimCommand = dimCommand;
        this.brightCommand = brightCommand;
    }

    public void pressOn() {
        onCommand.execute();
    }

    public void pressOff() {
        offCommand.execute();
    }

    public void pressDim() {
        dimCommand.execute();
    }

    public void pressBright() {
        brightCommand.execute();
    }

}
