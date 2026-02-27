package products;

public class EnterpriseEmail implements EmailService {

    @Override
    public void sendEmail(String message) {
        System.out.println("Enviando EMAIL Empresarial: " + message);
    }
}