package placement_training_oops;

class Person {
    String name;
    int age;

    Person(String name, int age) {
        this.name = name;
        this.age = age;
    }
}

class Employee extends Person {
    int id;
    double sal;

    Employee(String name, int age, double sal, int id) {
        super(name, age);
        this.id = id;
        this.sal = sal;
    }
}

class Manager extends Employee {

    String department;

    Manager(String name, int age, double sal, int id, String department) {

        super(name, age, sal, id);

        this.department = department;
    }

    void display() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("ID: " + id);
        System.out.println("Salary: " + sal);
        System.out.println("Department: " + department);
    }
}

public class Combined_inheritance {

    public static void main(String[] args) {

        Manager m = new Manager("Arun", 30, 50000, 101, "IT");

        m.display();
    }
}