package Behavioral.ChainOfResponsibility;

public class Main {
    public static void main(String[] args) {
        Handler auth = new AuthenticationHandler();
        Handler authorization = new AuthorizationHandler();
        Handler validation = new ValidationHandler();
        Handler rateLimit = new RateLimitHandler();
        Handler business = new BusinessLogicHandler();

        auth.setNext(authorization)
                .setNext(validation)
                .setNext(rateLimit)
                .setNext(business);
        Request request = new Request(true, true, true, true);
        auth.handle(request);
    }
}