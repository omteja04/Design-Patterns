package Behavioral.Command.client;

import Behavioral.Command.domain.home.Light;
import Behavioral.Command.domain.home.LightBrightCommand;
import Behavioral.Command.domain.home.LightDimCommand;
import Behavioral.Command.domain.home.LightOffCommand;
import Behavioral.Command.domain.home.LightOnCommand;
import Behavioral.Command.invoker.RemoteControl;

// import Behavioral.Command.domain.banking.BankAccount;
// import Behavioral.Command.domain.banking.DepositCommand;
// import Behavioral.Command.domain.banking.WithdrawCommand;
// import Behavioral.Command.invoker.ATM;

public class Main {
    public static void main(String[] args) {

        // BankAccount account = new BankAccount(1000); // initialization only
        // ATM atm = new ATM();

        // atm.executeCommand(new DepositCommand(account, 100));
        // atm.executeCommand(new WithdrawCommand(account, 50));

        // System.out.println("--- Undo ---");
        // atm.undo();

        // System.out.println("--- Redo ---");
        // atm.redo();
        Light light = new Light();

        RemoteControl remote = new RemoteControl(new LightOnCommand(light),
                new LightOffCommand(light),
                new LightDimCommand(light),
                new LightBrightCommand(light));

        remote.pressOn();
        remote.pressDim();
        remote.pressBright();
        remote.pressOff();

    }
}
