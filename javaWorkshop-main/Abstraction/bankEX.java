abstract class Bank {
    abstract double getInterestRate();
}

class SBI extends Bank {
    @Override
    double getInterestRate() {
        return 6.5;
    }
}

class Main {
    public static void main(String[] args) {
        Bank bank = new SBI();
        System.out.println("Interest Rate: " + bank.getInterestRate() + "%");
    }
}