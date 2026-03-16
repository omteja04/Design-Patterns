package Behavioral.ChainOfResponsibility;

class BusinessLogicHandler extends Handler {

    public void handle(Request request) {
        System.out.println("Request processed successfully.");
    }
}
