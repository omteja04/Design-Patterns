package CreationalTask.provider.email.gmail;

import CreationalTask.provider.email.EmailProvider;

public class GmailEmailProvider implements EmailProvider {
    @Override
    public void sendEmail(String message) {
        System.out.println("Sending Email via Gmail with message: " + message);
    }
}
