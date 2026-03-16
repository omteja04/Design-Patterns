package CreationalTask.provider.email.outlook;

import CreationalTask.provider.email.EmailProvider;

public class OutlookEmailProvider implements EmailProvider {
    @Override
    public void sendEmail(String message) {
        System.out.println("Sending Email via Outlook with message: " + message);
    }
}
