
package com.example;
import jakarta.mail.*;
import jakarta.mail.internet.*;
import java.util.Properties;
import java.util.Scanner;

class GetSendInfo {
    static  Scanner scanner = new Scanner(System.in);
    public static void main(String[] args) throws InterruptedException {
        String UserMail = GetData("Pleas enter your email");
        if (UserMail != null) {

            System.out.println("\u001B[32m" + "The email is: " + UserMail);

            String UserEmailPassword = GetData("Pleas Enter the email Password");
            if (UserEmailPassword != null) {
                System.out.println("\u001B[32m" + "The Password is " + UserEmailPassword);

                String EmailToSpam = GetData("Pleas Enter the email to spam");
                if (EmailToSpam != null) {
                    System.out.println("\u001B[32m" + "The email to spam is: " + EmailToSpam);
                    String Massage = GetData("Pleas Enter the Message to spam");
                    if (Massage != null) {
                        System.out.println("\u001B[32m" + "The Message to spam is: " + Massage);
                        String SpamTime = GetData("Pleas Enter a number to spam");
                        String number = SpamTime.replaceAll("[^0-9]", "");
                        int result = Integer.parseInt(number);
                        if (result > 0) {
                            System.out.println("\u001B[32m" + "The Message to spam is: " + Massage);
                            for (int i = 0; i < result; i++) {

                                SendEmail(Massage, EmailToSpam, UserMail, UserEmailPassword);
                                Thread.sleep(2000);
                            }
                        }
                    }
                }

            }
        }

    }

    public static String GetData(String AskMessage) {

        System.out.println("-".repeat(5) + AskMessage + "-".repeat(5));
        String Input = scanner.nextLine();
        return Input;
    }

    public static void SendEmail(String UserMessage, String EmailToSpam, String EmailUser, String PasswordUser) {
        Properties props = new Properties();
        props.put("mail.smtp.host", "smtp.gmail.com");
        props.put("mail.smtp.port", "587");
        props.put("mail.smtp.auth", "true");
        props.put("mail.smtp.starttls.enable", "true");

        Session session = Session.getInstance(props, new Authenticator() {
            protected PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication(EmailUser, PasswordUser);
            }
        });

        try {
            Message message = new MimeMessage(session);
            message.setFrom(new InternetAddress(EmailUser));
            message.setRecipient(Message.RecipientType.TO, new InternetAddress(EmailToSpam));
            message.setSubject("subject" + System.currentTimeMillis());
            message.setText(UserMessage);
            Transport.send(message);
            System.out.println("\u001B[32m" + "Email send!" + "\u001B[0m");

        } catch (MessagingException e) {
            System.out.println("\u001B[31m" + "error: " + e.getMessage() + "\u001B[0m");
        }
    }
}
