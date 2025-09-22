abstract class Animal{
    public void walk(){
    
    }
 }
 class Horse extends Animal{
    
    public void walk(){
        System.out.println("Walks on 4 legs");

    }
 }
 class Chicken extends Animal{
   
    public void walk(){
        System.out.println("walks on 2 legs");
    }
 }
 //here we don't require to use or show animal class to user
 //it is like it is not used but is not used ;just to define which are required

 public class Abstraction{
    public static void main(String[] args) {
        Horse horse1=new Horse();
        horse1.walk();
        // Animal animal =new Animal();//cannot be instantiated so will not work
        // animal.walk();
    } 
 }  