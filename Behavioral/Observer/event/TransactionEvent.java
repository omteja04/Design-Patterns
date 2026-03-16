package Behavioral.Observer.event;

public final class TransactionEvent implements Event {

    private final String accountId;
    private final double amount;
    private final boolean international;
    private final boolean homeBranch;
    private final String transactionType;

    public TransactionEvent(
            String accountId,
            double amount,
            boolean international,
            boolean homeBranch,
            String transactionType) {
        this.accountId = accountId;
        this.amount = amount;
        this.international = international;
        this.homeBranch = homeBranch;
        this.transactionType = transactionType;
    }

    public String getAccountId() {
        return accountId;
    }

    public double getAmount() {
        return amount;
    }

    public boolean isInternational() {
        return international;
    }

    public String getTransactionType() {
        return transactionType;
    }

    public boolean isHomeBranch() {
        return homeBranch;
    }
}
