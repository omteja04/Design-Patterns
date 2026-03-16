package CreationalTask.provider.sms.aws;

import CreationalTask.provider.sms.SMSProvider;

public class AwsSnsSmsProvider implements SMSProvider {
    @Override
    public void sendSMS(String message) {
        System.out.println("Sending SMS via AWS SNS with message: " + message);
    }

}