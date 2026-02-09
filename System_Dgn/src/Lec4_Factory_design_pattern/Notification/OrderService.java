package Lec4_Factory_design_pattern.Notification;

//OrderService will
public class OrderService {
    SmsNotification smsNotification=new SmsNotification();
    EmailNotification emailNotification=new EmailNotification();

    public void sendEmailNotification() {
        emailNotification.send();
    }
    public void sendSmsNotification(){
        smsNotification.send();
    }
}
