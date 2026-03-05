public class Students {
    String Name;
    int age;

    Students(String StudentName, int Studentage) {
        this.Name = StudentName;
        this.age = Studentage;

    }

    public  void Dispaly() {
        System.out.println(Name + age);
    }

    public static void main(String[] args) {
        Students obj1 = new Students("Tharun", 23);
        Students obj2 = new Students("Tharun Kumar", 23);
        obj1.Dispaly();
        obj2.Dispaly();
    }
}