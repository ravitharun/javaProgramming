public class Employee {
    String name;

    double salary;

    public static void Employee(String Empname, double EmpSalary) {
        System.out.println(Empname+EmpSalary);

    }

    void increaseSalary(double amount) {
        salary = salary + amount;
        System.out.println(salary);
    }

    void display() {
        System.out.println(name + salary);
    }

    public static void main(String[] args) {
        // Employee e1 = new Employee("Ravi", 50000);
        Employee("tharun", 244344);
        // e1.increaseSalary(5000);
        // e1.display();
    }
}
