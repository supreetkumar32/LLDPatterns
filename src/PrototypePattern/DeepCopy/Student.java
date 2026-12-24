package PrototypePattern.DeepCopy;

class Student {
    String name;
    Address address;

    Student(String name, Address address) {
        this.name = name;
        this.address = address;
    }

    Student deepCopy() {
        return new Student(
            this.name,
            new Address(this.address.city)
        );
    }
}
