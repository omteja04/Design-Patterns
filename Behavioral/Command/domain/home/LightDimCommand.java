package Behavioral.Command.domain.home;

import Behavioral.Command.core.Command;

public class LightDimCommand implements Command {
    private Light light;

    public LightDimCommand(Light light) {
        this.light = light;
    }

    @Override
    public void execute() {
        light.dim();
    }

    @Override
    public void undo() {
        light.bright();
    }
}
