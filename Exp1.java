class Student {
    String name;
    int age;
    String Branch;
    Student(String n, int a, String b) {
        name = n;
        age = a;
        Branch = b;
    }
    void display() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Branch: " + Branch);
        System.out.println("-------------------");
    }
    public static void main(String[] args) {
        Student s1 = new Student("harshith", 20, "CSE(ICB)");
        Student s2 = new Student("Pavan", 22, "CSE(R&AI)");
        Student s3 = new Student("Sanjay", 21, "CSE(ICB)");

        s1.display();
        s2.display();
        s3.display();
    }
}