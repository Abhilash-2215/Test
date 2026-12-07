class Payment {
    void processPayment() {
        System.out.println("Processing Payment...");
    }
}

class UPIPayment extends Payment {
    String upiId;

    UPIPayment(String upiId) {
        this.upiId = upiId;
    }

    @Override
    void processPayment() {
        System.out.println("UPI Payment Successful");
        System.out.println("UPI ID: " + upiId);
    }
}

class CardPayment extends Payment {
    String cardNumber;

    CardPayment(String cardNumber) {
        this.cardNumber = cardNumber;
    }

    @Override
    void processPayment() {
        System.out.println("Card Payment Successful");
        System.out.println("Card Number: " + cardNumber);
    }
}

class NetBankingPayment extends Payment {
    String bankName;

    NetBankingPayment(String bankName) {
        this.bankName = bankName;
    }

    @Override
    void processPayment() {
        System.out.println("Net Banking Payment Successful");
        System.out.println("Bank Name: " + bankName);
    }
}

public class PaymentDemo {
    public static void main(String[] args) {

        Payment p;

        p = new UPIPayment("abhi@upi");
        p.processPayment();

        System.out.println();

        p = new CardPayment("1234-5678-9012-3456");
        p.processPayment();

        System.out.println();

        p = new NetBankingPayment("SBI");
        p.processPayment();
    }
}