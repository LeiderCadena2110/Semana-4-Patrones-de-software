package factory;

import products.*;

public class BasicFactory implements NotificationFactory {

    @Override
    public EmailService createEmailService() {
        return new BasicEmail();
    }

    @Override
    public SMSService createSMSService() {
        return new BasicSMS();
    }
}