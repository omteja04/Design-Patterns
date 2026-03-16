package Behavioral.ChainOfResponsibility;

public class AuthenticationHandler extends Handler {
    @Override
    public void handle(Request request) {
        if (!request.authenticated) {
            System.out.println("Authentication failed.");
            return;
        }
        System.out.println("Authentication successful.");
        if (next != null) {
            next.handle(request);
        }
    }

}
