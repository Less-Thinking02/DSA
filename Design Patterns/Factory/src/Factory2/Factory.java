//Problem Statement: Payment Factory
//
//You are building a backend service for an e-commerce app.
//Depending on the payment method selected by the user in the frontend, you must create the correct Payment object.
//
//Requirements:
//
//Create an interface Payment with a method pay(double amount).
//
//Implement classes:
//
//CreditCardPayment → prints "Paid {amount} using Credit Card".
//
//PaypalPayment → prints "Paid {amount} using PayPal".
//
//UPIPayment → prints "Paid {amount} using UPI".
//
//Create a factory class PaymentFactory with method:
//
//public static Payment getPayment(String method)
//
//
//In main(), ask user input (via Scanner) for payment type and call the factory.


package Factory2;

interface Payment{
void pay(double amount);
        }

        class CreditCardPayment implements  Payment
        {
          public void pay(double amount){

                System.out.println("Paid" + amount + "using Credit Card");
            }
        }

        class PaypalPayment implements  Payment
        {
            public void pay(double amount){

                System.out.println("Paid" + amount + "using Paypal");
            }
        }

        class UPIPayment implements  Payment {
            public void pay(double amount){

                System.out.println("Paid" + amount + "using UPI");
            }
        }

class PaymentFactory {
    public static Payment getPayment(String method) {
        if (method == null) return null;
        method = method.toLowerCase();

        switch (method) {
            case "credit":
                return new CreditCardPayment();
            case "paypal":
                return new PaypalPayment();
            case "upi":
                return new UPIPayment();
            default:
                return null;
        }
    }
}


