class TestAge {

    static void checkAge(int age) throws Error, EmptyAGeerror {
        System.out.println(age + " " + "age");
        if (age == 0) {
            throw new EmptyAGeerror("Age is Required");
        }
        if (age < 18) {
            throw new Error("Age must be 18 or above");
        }

        else {
            System.out.println("Eligible");
        }

    }

    public static void main(String[] args) {

        try {
            // checkAge(15);
            checkAge(0);
        } catch (Error e) {
            System.out.println("Exception: " + e.getMessage());
        } catch (EmptyAGeerror e) {
            System.out.println("Exception: " + e);
        }

    }
}