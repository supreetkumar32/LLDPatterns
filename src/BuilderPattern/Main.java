package BuilderPattern;

public class Main {
    public static void main(String[] args) {
        Student s1 = new Student.Builder()
            .setName("Rahul")
            .setAge(21)
            .setEmail("rahul@gmail.com")
            .setDepartment("CSE")
            .build();

        System.out.println(s1.name);
        System.out.println(s1.age);
        System.out.println(s1.email);
        System.out.println(s1.department);
    }
}
