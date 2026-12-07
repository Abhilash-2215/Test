class MobileRecharge {
    private double balance;

    public void recharge(String mobile, double amount) {
        if (mobile.length() == 10 && amount > 0) {
            balance = amount;
            System.out.println("Recharge Successful");
            System.out.println("Mobile: " + mobile);
            System.out.println("Amount: " + balance);
        } else {
            System.out.println("Invalid Mobile Number or Amount");
        }
    }
}

 class Main {
    public static void main(String[] args) {
        MobileRecharge m = new MobileRecharge();

        m.recharge("9876543210", 299);
    }
}