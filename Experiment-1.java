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
        Student s1 = new Student("Rehan", 20, "Computer Science");
        Student s2 = new Student("ziya", 22, "Mechanical Engineering");
        Student s3 = new Student("Ahmed", 21, "Electrical Engineering");

        s1.display();
        s2.display();
        s3.display();
    }
}