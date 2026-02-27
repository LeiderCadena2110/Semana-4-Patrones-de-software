package ui;

import factory.*;
import products.*;

import javax.swing.*;
import java.awt.*;

public class MainUI extends JFrame {

    private JComboBox<String> providerCombo;
    private JTextArea messageArea;
    private JButton sendButton;

    public MainUI() {
        setTitle("Sistema de Notificaciones - Abstract Factory");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        providerCombo = new JComboBox<>(new String[]{"Enterprise", "Basic"});
        messageArea = new JTextArea(5, 20);
        sendButton = new JButton("Enviar Notificación");

        add(providerCombo, BorderLayout.NORTH);
        add(new JScrollPane(messageArea), BorderLayout.CENTER);
        add(sendButton, BorderLayout.SOUTH);

        sendButton.addActionListener(e -> sendNotification());

        setVisible(true);
    }

    private void sendNotification() {

        String provider = (String) providerCombo.getSelectedItem();
        NotificationFactory factory;

        if (provider.equals("Enterprise")) {
            factory = new EnterpriseFactory();
        } else {
            factory = new BasicFactory();
        }

        EmailService email = factory.createEmailService();
        SMSService sms = factory.createSMSService();

        String message = messageArea.getText();

        email.sendEmail(message);
        sms.sendSMS(message);

        JOptionPane.showMessageDialog(this, "Notificación enviada correctamente");
    }
}