package factory;

import products.EmailService;
import products.SMSService;

public interface NotificationFactory {
    EmailService createEmailService();
    SMSService createSMSService();
}