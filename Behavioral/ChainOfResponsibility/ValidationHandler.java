package Behavioral.ChainOfResponsibility;

class ValidationHandler extends Handler {

    public void handle(Request request) {
        if (!request.valid) {
            System.out.println("Validation failed");
            return;
        }
        System.out.println("Validation passed");
        if (next != null)
            next.handle(request);
    }
}
