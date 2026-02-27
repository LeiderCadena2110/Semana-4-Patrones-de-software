package products;

public class BasicEmail implements EmailService {

    @Override
    public void sendEmail(String message) {
        System.out.println("Enviando EMAIL Básico: " + message);
    }
}
package products;

public class BasicSMS implements SMSService {

    @Override
    public void sendSMS(String message) {
        System.out.println("Enviando SMS Básico: " + message);
    }
}