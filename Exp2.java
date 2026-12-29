class Student{
    String name;
    int id;
    String branch;
    Student(String n,int i,String b){
        name=n;
        id=i;
        branch=b;
    }
    void display(){
        System.out.println("student name:"+name);
        System.out.println("student id="+id);
        System.out.println("student branch="+branch);
        System.out.println("----------------------");
    }
    public static void main(String[] args){
        Student s1=new Student("Harshith",44,"cse(icb)");
        Student s2=new Student("sanjay",29,"cse(icb)");
        Student s3=new Student("pavan",18,"cse(r&ai)");
        s1.display();
        s2.display();
        s3.display();
    }
}

