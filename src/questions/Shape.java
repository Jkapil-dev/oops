//	4	Create a class Shape with a method area().
//	Derive classes Circle and Rectangle from it and override the method.
package questions;

public class Shape {
    float area;
    public void calcArea(){
    }

    public  float getArea() {
        return area;
    }

    public static void main(String[] args){
        Circle newCircle= new Circle(2);
        newCircle.calcArea();
        System.out.println("Area of Circle:"+newCircle.getArea());


        Rectangle newRectangle=new Rectangle(4,6);
        newRectangle.calcArea();
        System.out.println("Area of Rectangle:"+newRectangle.getArea());
    }

}
    class Circle extends Shape{
        int radius;
    Circle(int userRadius){
        this.radius=userRadius;
    }
    public void calcArea(){
        this.area=(this.radius*this.radius*3.142F);
    }

}
    class Rectangle extends Shape{
        int length ,width;
        Rectangle(int length ,int width){
            this.length=length;
            this.width=width;
        }
        public void calcArea(){
            this.area=this.length*this.width;
        }
    }
