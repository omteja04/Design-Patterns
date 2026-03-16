package CreationalTask.providerfactory;

import CreationalTask.provider.email.EmailProvider;
import CreationalTask.provider.push.PushProvider;
import CreationalTask.provider.sms.SMSProvider;

public interface ProviderFactory {
    EmailProvider createEmailProvider();

    SMSProvider createSMSProvider();

    PushProvider createPushProvider();
}
