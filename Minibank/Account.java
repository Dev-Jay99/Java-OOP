public class Account {
    private static long accountCounter = 0;

    private final String accountNumber;
    private String ownerName;
    private long balance;
    private boolean active;

    public Account(String ownerName, long openingBalance) {
        this.ownerName = ownerName;
        this.balance = openingBalance >= 0 ? openingBalance : 0;
        this.active = true;
        this.accountNumber = generateAccountNumber();
    }

    public Account(String ownerName) {
        this(ownerName, 0);
    }

    private static String generateAccountNumber() {
        accountCounter++;
        return "AC" + String.format("%04d", accountCounter);
    }

    public void deposit(long amount) {
        if (amount < 0) {
            return;
        }

        balance += amount;
    }

    public boolean withdraw(long amount) {
        if (amount < 0 || amount > balance) {
            return false;
        }

        balance -= amount;
        return true;
    }

    public boolean transferTo(Account target, long amount) {
        if (!withdraw(amount)) {
            return false;
        }

        target.deposit(amount);
        return true;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public String getOwnerName() {
        return ownerName;
    }

    public long getBalance() {
        return balance;
    }

    public boolean isActive() {
        return active;
    }
}
