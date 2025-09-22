//7	Method Overloading & Overriding:
//Create a Calculator class with overloaded add() methods and then create a subclass ScientificCalculator that overrides a method.
package questions;

public class Calculator {
    int number1=3,number2=4,number3=5;
    public void add(){

    }
    public int add(int number1){
        return (number1+2);
    }
    public int add(int number1,int number2){
        return number1+number2;
    }
    public int add(int number1,int number2,int number3){
        return number1+number2+number3;
    }
    public static void main(String[] args){
        ScientificCalculator newCalc=new ScientificCalculator();
        System.out.println(newCalc.add(1,2,3));
    }
}

class ScientificCalculator extends Calculator{
    @Override
    public int add(int number1,int number2,int number3){
        return number1+number2+number3+4;
    }
}
