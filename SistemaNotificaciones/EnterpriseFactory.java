package factory;

import products.*;

public class EnterpriseFactory implements NotificationFactory {

    @Override
    public EmailService createEmailService() {
        return new EnterpriseEmail();
    }

    @Override
    public SMSService createSMSService() {
        return new EnterpriseSMS();
    }
}