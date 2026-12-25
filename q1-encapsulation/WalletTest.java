// Charles Sackey, 22454158, Question 1

public class WalletTest {
    public static void main(String[] args) {
        MoMoWallet ama = new MoMoWallet("Ama Mensah", "0241234567", "1234");
        MoMoWallet kofi = new MoMoWallet("Kofi Asare", "0209876890", "4321");

        System.out.println("Valid deposit: " + ama.deposit(1500.0));
        System.out.println("Invalid deposit: " + ama.deposit(0.0));
        System.out.println("Wrong-PIN withdrawal: " + ama.withdraw(100.0, "9999"));
        System.out.println("Successful withdrawal: " + ama.withdraw(300.0, "1234"));
        System.out.println("Transfer: " + ama.transfer(kofi, 150.0, "1234"));
        System.out.println("Larger-than-balance withdrawal: " + ama.withdraw(5000.0, "1234"));
        System.out.println("Daily-limit withdrawal: " + ama.withdraw(4600.0, "1234"));
        System.out.println("PIN change: " + ama.changePin("1234", "2468"));

        try {
            new MoMoWallet("Bad Phone", "123456789", "1234");
        } catch (IllegalArgumentException error) {
            System.out.println("Phone validation: caught IllegalArgumentException");
        }

        System.out.println(ama);
        System.out.println(kofi);
    }
}
