public class Account {

    private String id;
    private String name;
    private int balance;

    public Account() {

    }

    public Account(String id, String name, int balance) {
        this.id = id;
        this.name = name;
        this.balance = balance;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getBalance() {
        return balance;
    }

    public void setId(String id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setBalance(int balance) {
        this.balance = balance;
    }

    public int credit(int amount) {
        if (amount > 0) {
            balance += amount;
        } else {
            System.out.println("Credit should be above zero");
        }
        return balance;
    }

    public int debit(int amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
        } else {
            System.out.println("You want to debit: " + amount + ", while you only have: " + balance);
        }
        return balance;
    }

    public int transferTo(Account another, int amount) {
        if (amount > 0 && amount <= balance) {
            another.setBalance(another.getBalance() + amount);
            balance -= amount;
        } else {
            System.out.println("You want to transfer: " + amount + ", while you only have: " + balance);
        }
        return balance;
    }

    public String toString() {
        return "id=" + id + ", name=" + name + ", balance=" + balance;
    }
}
