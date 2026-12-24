package BuilderPattern;

class Student {
    String name;
    int age;
    String email;
    String department;

    private Student(Builder builder) {
        this.name = builder.name;
        this.age = builder.age;
        this.email = builder.email;
        this.department = builder.department;
    }

    static class Builder {
        String name;
        int age;
        String email;
        String department;

        Builder setName(String name) {
            this.name = name;
            return this;
        }

        Builder setAge(int age) {
            this.age = age;
            return this;
        }

        Builder setEmail(String email) {
            this.email = email;
            return this;
        }

        Builder setDepartment(String department) {
            this.department = department;
            return this;
        }

        Student build() {
            return new Student(this);
        }
    }
}
