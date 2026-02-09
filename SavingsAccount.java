class SavingsAccount extends Account {

    public SavingsAccount(int accNo, String name, double balance) {
        super(accNo, name, balance);
    }

    @Override
    public void calculateInterest() {
        double interest = balance * 0.04;
        balance += interest;
        System.out.println("Savings Interest Added: " + interest);
    }
}
