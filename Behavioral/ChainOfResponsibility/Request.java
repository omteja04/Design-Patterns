package Behavioral.ChainOfResponsibility;

public class Request {

    boolean authenticated;
    boolean authorized;
    boolean valid;
    boolean rateLimited;

    Request(boolean authenticated, boolean authorized, boolean valid, boolean rateLimited) {
        this.authenticated = authenticated;
        this.authorized = authorized;
        this.valid = valid;
        this.rateLimited = rateLimited;
    }

}