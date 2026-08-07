import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Optional;
import org.mindrot.jbcrypt.BCrypt;

public class AccountService {

    private ArrayList<Account> accounts = new ArrayList<>();

    public boolean createAccount(int id,
                                 String name,
                                 String pin,
                                 AccountType type) {

        if (id <= 0) {
            return false;
        }

        if (name == null || name.isBlank()) {
            return false;
        }

        if (pin == null || pin.isBlank()) {
            return false;
        }

        if (type == null) {
            return false;
        }

        for (Account a : accounts) {
            if (a.getId() == id) {
                return false;
            }
        }

        String hash = BCrypt.hashpw(pin, BCrypt.gensalt());

        accounts.add(
                new Account(
                        id,
                        name,
                        hash,
                        type,
                        BigDecimal.ZERO
                )
        );

        return true;
    }

    public boolean deposit(int id, BigDecimal amount) {

        if (amount == null ||
                amount.compareTo(BigDecimal.ZERO) <= 0) {
            return false;
        }

        Optional<Account> acc = findAccount(id);

        if (acc.isPresent()) {

            Account a = acc.get();

            a.setBalance(
                    a.getBalance().add(amount)
            );

            return true;
        }

        return false;
    }

    public boolean withdraw(int id, BigDecimal amount) {

        if (amount == null ||
                amount.compareTo(BigDecimal.ZERO) <= 0) {
            return false;
        }

        Optional<Account> acc = findAccount(id);

        if (acc.isPresent()) {

            Account a = acc.get();

            if (a.getBalance().compareTo(amount) < 0) {
                return false;
            }

            a.setBalance(
                    a.getBalance().subtract(amount)
            );

            return true;
        }

        return false;
    }

    public Optional<BigDecimal> checkBalance(int id) {

        Optional<Account> acc = findAccount(id);

        if (acc.isPresent()) {
            return Optional.of(
                    acc.get().getBalance()
            );
        }

        return Optional.empty();
    }

    private Optional<Account> findAccount(int id) {

        for (Account a : accounts) {

            if (a.getId() == id) {
                return Optional.of(a);
            }
        }

        return Optional.empty();
    }

    public boolean verifyPin(int id, String pin) {

        Optional<Account> acc = findAccount(id);

        if (acc.isPresent()) {

            return BCrypt.checkpw(
                    pin,
                    acc.get().getPinHash()
            );
        }

        return false;
    }
}