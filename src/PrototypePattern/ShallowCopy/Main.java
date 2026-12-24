package PrototypePattern.ShallowCopy;

public class Main {
    public static void main(String[] args) throws Exception {
        Student s1 = new Student(
            "Rahul", new Address("Bangalore")
        );

        Student s2 = (Student) s1.clone();

        s2.address.city = "Chennai";

        System.out.println(s1.address.city);
        System.out.println(s2.address.city);
    }
}
