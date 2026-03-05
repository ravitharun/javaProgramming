
public class AgeException extends Exception {

    AgeException(String message) {
        System.out.println("Message" + " " + message);
        super(message);
    }

}

class AgeExceptionEmpty extends Exception {

    AgeExceptionEmpty(String message) {
        System.out.println("Message" + " " + message);
        super(message);
    }

}

class Test {

    static void checkAge(int age) throws AgeException,AgeExceptionEmpty {
        if(age==18){
            throw new AgeExceptionEmpty("You can Vote.");
        }

        if (age < 18) {
           throw new AgeException("Age must be 18 or above");
        }

        System.out.println("You can vote");
    }

    public static void main(String[] args) {

        try {
            checkAge(22);
        } catch (AgeException e) {
            System.out.println(e.getMessage());
        } catch (AgeExceptionEmpty e) {
            System.out.println(e.getMessage());
        }

    }

}