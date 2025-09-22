//1	Create a Student class with fields: name, roll number, marks.
// Include constructor and a method to display the student’s details.
package questions;

public class Student {
        String name;
        int roll_no , marks;

Student(String name , int roll_no ,int marks){
    this.name=name;
    this.marks=marks;
    this.roll_no=roll_no;
}
void Display_details(){
        System.out.println("Student name:"+name);
        System.out.println("Student roll_no:"+roll_no);
        System.out.println("Student marks:"+marks);
    }

public static void main(String[] args){
    Student newStudent=new Student("raju",33,24);
    newStudent.Display_details();


}
}
