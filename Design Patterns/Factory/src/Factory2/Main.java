

package Factory2;

import java.util.*;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter payment method (credit/paypal/upi): ");
        String method = sc.nextLine();

        Payment p1  = PaymentFactory.getPayment(method);
        p1.pay(200);
    }
}
