package products;

public class EnterpriseSMS implements SMSService {

    @Override
    public void sendSMS(String message) {
        System.out.println("Enviando SMS Empresarial: " + message);
    }
}