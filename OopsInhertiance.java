
class Parent {
    public static void ParentFunction() {
        System.out.println("ParentFunction calling.");
    }
}

class Child extends Parent {
    // void ChildClassFunction() {
    // System.out.println("Child Class Function Calling.");
    // }
    public static void ChildClassFunction() {
        System.out.println("Child Class Function Calling.");
    }
}

public class OopsInhertiance {
    public static void main(String[] args) {
        // Child obj1 = new Child();
        Child.ChildClassFunction();
        Child.ParentFunction();
    }
}
