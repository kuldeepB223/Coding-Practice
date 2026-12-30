import java.math.BigDecimal;

/**
 * Module 04: Encapsulation, Constructor Chaining, Invariants, static, final, and Init Order.
 */
public class EncapsulationAndConstructors {
    static class BankAccount {
        private static int nextAccountNumber = 1001; // shared across all instances

        private final int accountNumber;             // immutable once assigned
        private final String owner;
        private BigDecimal balance;

        // Primary constructor
        public BankAccount(String owner, BigDecimal initialDeposit) {
            if (owner == null || owner.isBlank()) {
                throw new IllegalArgumentException("Owner name is required");
            }
            if (initialDeposit == null || initialDeposit.signum() < 0) {
                throw new IllegalArgumentException("Initial deposit cannot be negative");
            }
            this.accountNumber = nextAccountNumber++;
            this.owner = owner.strip();
            this.balance = initialDeposit;
        }

        // Constructor chaining via this(...)
        public BankAccount(String owner) {
            this(owner, BigDecimal.ZERO);
        }

        public void deposit(BigDecimal amount) {
            if (amount == null || amount.signum() <= 0) {
                throw new IllegalArgumentException("Deposit must be positive");
            }
            balance = balance.add(amount);
        }

        public boolean withdraw(BigDecimal amount) {
            if (amount == null || amount.signum() <= 0) {
                throw new IllegalArgumentException("Withdrawal must be positive");
            }
            if (balance.compareTo(amount) < 0) {
                return false; // invariant protected: no overdraft
            }
            balance = balance.subtract(amount);
            return true;
        }

        public int getAccountNumber() { return accountNumber; }
        public String getOwner() { return owner; }
        public BigDecimal getBalance() { return balance; }

        @Override
        public String toString() {
            return "BankAccount{#" + accountNumber + ", owner='" + owner + "', balance=" + balance + "}";
        }
    }

    static class ParentInit {
        static { System.out.println("  [1] Parent static block"); }
        { System.out.println("  [3] Parent instance block"); }
        ParentInit() { System.out.println("  [4] Parent constructor"); }
    }

    static class ChildInit extends ParentInit {
        static { System.out.println("  [2] Child static block"); }
        { System.out.println("  [5] Child instance block"); }
        ChildInit() { System.out.println("  [6] Child constructor"); }
    }

    public static void main(String[] args) {
        System.out.println("=== 1. Encapsulation & Invariants ===");
        BankAccount a1 = new BankAccount("Priya", new BigDecimal("1000.00"));
        BankAccount a2 = new BankAccount("Rohan");
        a1.deposit(new BigDecimal("250.50"));
        boolean withdrewTooMuch = a1.withdraw(new BigDecimal("5000.00"));
        System.out.println(a1 + " | overdraft allowed? " + withdrewTooMuch);
        System.out.println(a2);

        System.out.println("\n=== 2. Initialization Order ===");
        new ChildInit();
        System.out.println("-- Creating second ChildInit (static blocks won't re-run) --");
        new ChildInit();
    }
}
