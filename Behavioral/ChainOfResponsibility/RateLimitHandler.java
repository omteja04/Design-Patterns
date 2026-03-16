package Behavioral.ChainOfResponsibility;

class RateLimitHandler extends Handler {

    public void handle(Request request) {
        if (!request.rateLimited) {
            System.out.println("Rate limit exceeded");
            return;
        }
        System.out.println("Rate limit passed");
        if (next != null)
            next.handle(request);
    }
}
