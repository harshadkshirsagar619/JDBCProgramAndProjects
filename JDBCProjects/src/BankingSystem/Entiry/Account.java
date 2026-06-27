package BankingSystem.Entiry;

public class Account {

    private String full_name;

    private String email;

    private int balance;

    private String security_pin;

    public Account(String full_name, String email, int balance, String security_pin) {
        this.full_name = full_name;
        this.email = email;
        this.balance = balance;
        this.security_pin = security_pin;
    }

    public String getFull_name() {
        return full_name;
    }

    public void setFull_name(String full_name) {
        this.full_name = full_name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public int getBalance() {
        return balance;
    }

    public void setBalance(int balance) {
        this.balance = balance;
    }

    public String getSecurity_pin() {
        return security_pin;
    }

    public void setSecurity_pin(String security_pin) {
        this.security_pin = security_pin;
    }

    @Override
    public String toString() {
        return "Account{" +
                "full_name='" + full_name + '\'' +
                ", email='" + email + '\'' +
                ", balance=" + balance +
                ", security_pin='" + security_pin + '\'' +
                '}';
    }
}
