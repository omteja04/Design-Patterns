package CreationalTask.provider.sms.twilio;

import CreationalTask.provider.sms.SMSProvider;

public class TwilioSMSProvider implements SMSProvider {
    @Override
    public void sendSMS(String message) {
        System.out.println("Sending SMS via Twilio with message: " + message);
    }
}
