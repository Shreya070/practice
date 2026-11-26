package javapra;

@FunctionalInterface
interface SimpleInterest {
    double calculate(double p, double r, double t);
}
 
public class SimpleInterestCalc {
    public static void main(String[] args) {
       
        SimpleInterest si = (var p, var r, var t) -> (p * r * t) / 100;
        
        double result = si.calculate(10000, 5, 2);
        System.out.println("Simple Interest: " + result);
    }
}
  
/*1. instance variable(class) - Because java wants this field should explicitly clear if all field will be var than how can we understand what type of field is this need to go through the whole code.

2. method parameter - if we call the method we need to know what exactly type of argument need to be accepted.

3.return type - if will be var than will not have any idea what type we are getting back.

4 lambda exp - if we use var than need to use it for all the variable as same it should not be mixed type.

5. constructor - same as like method because it define how object are created.
*/