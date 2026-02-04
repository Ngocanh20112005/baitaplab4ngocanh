public class Main {
    public static void main(String[] args) {
        BankAccount acc = new BankAccount();
        acc.setAccountNumber("123");
        acc.setOwnerName("Ngoc Anh");

        acc.deposit(1000);
        acc.displayInfo();

        acc.withdraw(400);
        acc.displayInfo();
    }
}
