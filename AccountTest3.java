public class AccountTest3 {
    public static void main(String[] args) {
        SavingAccount3 sa1 = new SavingAccount3();
        sa1.name = "Juju";
        sa1.balance = 1000;
        sa1.setTermAndRate(24); // 24 bulan rate 1.5%

        // Simulai bunga selama 5 bulan
        for (int i = 0; i < 5; i++) {
            sa1.earnInterest();
        }
    }
}