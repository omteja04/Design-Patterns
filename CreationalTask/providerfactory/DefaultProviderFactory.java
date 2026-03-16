package CreationalTask.providerfactory;

import CreationalTask.provider.email.EmailProvider;
import CreationalTask.provider.email.gmail.GmailEmailProvider;
import CreationalTask.provider.push.PushProvider;
import CreationalTask.provider.push.firebase.FirebasePushProvider;
import CreationalTask.provider.sms.SMSProvider;
import CreationalTask.provider.sms.twilio.TwilioSMSProvider;

public class DefaultProviderFactory implements ProviderFactory {

    @Override
    public EmailProvider createEmailProvider() {
        return new GmailEmailProvider();
    }

    @Override
    public SMSProvider createSMSProvider() {
        return new TwilioSMSProvider();
    }

    @Override
    public PushProvider createPushProvider() {
        return new FirebasePushProvider();
    }
}
