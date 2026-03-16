package CreationalTask.providerfactory;

import CreationalTask.provider.email.EmailProvider;
import CreationalTask.provider.email.outlook.OutlookEmailProvider;
import CreationalTask.provider.push.PushProvider;
import CreationalTask.provider.push.onesignal.OneSignalPushProvider;
import CreationalTask.provider.sms.SMSProvider;
import CreationalTask.provider.sms.aws.AwsSnsSmsProvider;

public class AlternateProviderFactory implements ProviderFactory {

    @Override
    public EmailProvider createEmailProvider() {
        return new OutlookEmailProvider();
    }

    @Override
    public SMSProvider createSMSProvider() {
        return new AwsSnsSmsProvider();
    }

    @Override
    public PushProvider createPushProvider() {
        return new OneSignalPushProvider();
    }
}
