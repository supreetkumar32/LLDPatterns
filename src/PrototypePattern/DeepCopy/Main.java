package PrototypePattern.DeepCopy;

public class Main {
    public static void main(String[] args) {
        Student s1 = new Student(
            "Rahul", new Address("Bangalore")
        );

        Student s2 = s1.deepCopy();

        s2.address.city = "Chennai";

        System.out.println(s1.address.city);
        System.out.println(s2.address.city);
    }
}
