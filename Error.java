public class Error extends Exception {

    public Error(String message) {
        super(message);   // must be first
        System.out.println("Message " + message);
    }


}