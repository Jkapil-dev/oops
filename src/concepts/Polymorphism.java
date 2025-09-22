package concepts;

public class Polymorphism{


    public static void main(String[] args){
        Student student1=new Student();
        student1.printInfo(20);
        student1.printInfo("Shyam");
        student1.printInfo("Babu bhaiya", 29);
    }
}

class Student{

    String name;
    int age;
    public void printInfo(String name){
        System.out.println(name);
    }
    public void printInfo(int age){
        System.out.println(age);
    }

    public void printInfo(String name,int age){
        System.out.println(name+"  "+age);
    }
}

