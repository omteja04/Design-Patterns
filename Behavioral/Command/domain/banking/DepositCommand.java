package Behavioral.Command.domain.banking;

import Behavioral.Command.core.Command;

public class DepositCommand implements Command {
    private BankAccount bankAccount;
    private double amount;

    // Receiver as parameter
    public DepositCommand(BankAccount bankAccount, double amount) {
        this.bankAccount = bankAccount;
        this.amount = amount;
    }

    @Override
    public void execute() {
        bankAccount.deposit(amount);
    }

    @Override
    public void undo() {
        bankAccount.withdraw(amount);
    }

}
