import bank.Bank;


class Pen{//here we have created the class pen 
    String colour;//these are the properties of  class
    String type;
    public  void printcolour(){
        System.out.println(this.colour);
    }
    public static void write() {//this is method(function) of class pen
        System.out.println("Writing.....");
    }
    
}
class  Student{
    String name;
    int age;
    public void printInfo(){
        System.out.println("Student.java name:"+name);
        System.out.println("Student.java age:"+age);
    }
//non paramatric constriuctor is like blank function
    Student(String name, int age){//paranatric constructor
    this.name=name;//.name is property of class and name after '=' is paramater passed 
    this.age=age;
    System.out.println("Constructor called");
}


//copy constructors
Student(Student student_2){//copy constructors are used to create copy of the objects
//you just pass the object to it as paramater and it will copy it
this.name=student_2.name;
this.age=student_2.age;
}

}

public  class OOPS{

    public static void main(String[] args) {
        // Pen pen1=new Pen();//here we created a object using class 
        // pen1.colour="red";//here we assigned the properties to objects
        // pen1.type="gel";
        // pen1.write();
        // pen1.printcolour();
        // System.out.println(pen1.type);

        // Pen pen2=new Pen();
        // pen2.write(); 
        // pen2.type="normal";
        // pen2.printcolour();//here you did'nt set colour for pen2 so what would be output, guess?

         Student student_1=new Student("Raju",4);//Student.java() is constructor (which create objects)
         //there are 3 types of constructors;have same name as class;they don't return anything;you can call constructor only once for one object
         //1]Non-paramatrised;2]Paramatrised;3]Copy constructors
         student_1.printInfo();
         Student student_2=new Student(student_1);
        student_2.printInfo();
    










    }
}