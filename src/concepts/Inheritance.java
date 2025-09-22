 //Inheritance:when one class inhereit the properties of other class is called Inheritance
 //it increases reasuability
 //class from which properties are derieved is called "Base class(Parent class)" and class deriving properties is "Sub-class(child class)"
 //4types of inheritance:1]Single level inheritance;2]Multilevel Inheritance;3]hierarchical Inheritance;4]Hybrid Inheritance;5]multiple inheritance(not in java but in cpp)
 
 class Shape{
    String colour;
    public void area(){

    }

 }
 class Triangle extends Shape{//by keyword extend class Triangle inherited properties of class Shape
   //single level inheritance
    public void area(int length,int height){
        System.out.println((1/2)*length*height);
    }
 }
 class EqilateralTriangle extends Triangle{//multilevel inheritance
    public void area(int length,int height){
        System.out.println((1/2)*length*height);

    }
 }
 class Circle extends Shape{//hiererichal inheritance(multiple child class are inheriting common class)
    public void area(int radius){
        System.out.println((3.142)*radius*radius);
    }
 }
 //inhybrid you see various types of inheritance in single one
 public class Inheritance{
    public static void main(String[] args) {
        Triangle triangle1=new Triangle();
        triangle1.colour="red";//eg
    }
 }