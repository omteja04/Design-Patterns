package Behavioral.Command.domain.banking;

import Behavioral.Command.core.Command;

public class WithdrawCommand implements Command {
    private BankAccount bankAccount;
    private double amount;

    public WithdrawCommand(BankAccount bankAccount, double amount) {
        this.bankAccount = bankAccount;
        this.amount = amount;
    }

    @Override
    public void execute() {
        bankAccount.withdraw(amount);
    }

    @Override
    public void undo() {
        bankAccount.deposit(amount);
    }

}
