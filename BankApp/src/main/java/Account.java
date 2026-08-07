import java.math.BigDecimal;

public class Account {

    private int id;
    private String name;
    private String pinHash;
    private AccountType type;
    private BigDecimal balance;

    public Account(int id, String name, String pinHash,
                   AccountType type, BigDecimal balance) {

        this.id = id;
        this.name = name;
        this.pinHash = pinHash;
        this.type = type;
        this.balance = balance;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getPinHash() {
        return pinHash;
    }

    public AccountType getType() {
        return type;
    }

    public BigDecimal getBalance() {
        return balance;
    }

    public void setBalance(BigDecimal balance) {
        this.balance = balance;
    }
}