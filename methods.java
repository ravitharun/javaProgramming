// public class methods {

//     // public static void hellomain(String name) {
//     // System.err.println("hi"+name);
//     // }
//     public static void main(String[] args) {
//         // hellomain("tharun");
//         // check objName=new check();
//         String username = check.Studentsmain();
//         System.out.println(username+ " "+"userName");
//         // check objName1=new check();
//         // objName.Studentsmain();
//         // objName1.Studentsmain();

//     }

// }
public class methods {
    public String username;
   private String Email;

    methods(String usernames) {
        this.username = usernames;
        System.out.println(usernames + " " + "UserNames");
    }

    methods() {
        System.out.println("Default Constructior UserName");

    }

    public  void main() {
        methods onj = new methods("tharun kumar");
        methods onj2 = new methods();
    }
}