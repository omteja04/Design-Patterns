package Behavioral.ChainOfResponsibility;

public class AuthorizationHandler extends Handler {

    @Override
    public void handle(Request request) {
        if (!request.authorized) {
            System.out.println("Authorization failed.");
            return;
        }
        System.out.println("Authorization successful.");
        if (next != null) {
            next.handle(request);
        }
    }
}
