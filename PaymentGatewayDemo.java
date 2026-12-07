interface PaymentGateway {
    void makePayment();
    void refundPayment();
}

class UPI implements PaymentGateway {
    public void makePayment() {
        System.out.println("UPI Payment Successful");
        System.out.println("Amount: Rs.500");
    }

    public void refundPayment() {
        System.out.println("UPI Refund Successful");
    }
}

class CreditCard implements PaymentGateway {
    public void makePayment() {
        System.out.println("Credit Card Payment Successful");
        System.out.println("Amount: Rs.1000");
    }

    public void refundPayment() {
        System.out.println("Credit Card Refund Successful");
    }
}

class DebitCard implements PaymentGateway {
    public void makePayment() {
        System.out.println("Debit Card Payment Successful");
        System.out.println("Amount: Rs.750");
    }

    public void refundPayment() {
        System.out.println("Debit Card Refund Successful");
    }
}

public class PaymentGatewayDemo {
    public static void main(String[] args) {
        PaymentGateway pg;

        pg = new UPI();
        pg.makePayment();
        pg.refundPayment();

        System.out.println();

        pg = new CreditCard();
        pg.makePayment();
        pg.refundPayment();

        System.out.println();

        pg = new DebitCard();
        pg.makePayment();
        pg.refundPayment();
    }
}