public class Java_Method {
     // create a method
     // method with two parameters
    public int addMethod(int a,int b)
    {
        // return statement
        return a+b;
    }
      // method with no parameter
  public void display1() {
    System.out.println("Method without parameter");
  }

  // method with single parameter
  public void display2(int a) {
    System.out.println("Method with a single parameter: " + a);
  }
    public static void main(String[] args) {
        int num1=5;
        int num2=2;
         // create an object of Main
        Java_Method obj=new Java_Method();
         // calling method
        int sum=obj.addMethod(num1,num2);
        System.out.println("Sum is:"+sum);
        // calling method with no parameter
         obj.display1();
    
        // calling method with the single parameter
        obj.display2(24);

    }
}

/* 

Note: The method is not static. Hence, we are calling the method using the object of the class.
A method is a block of code that performs a specific task.
Advantages :The main advantage is code reusability. We can write a method once, and use it multiple times. We do not have to rewrite the entire code each time. Think of it as, "write once, reuse multiple times".

Types of Methods in Java
There are two types of methods in Java:
1. User-defined Methods
2. Standard Library Methods

User-defined Methods
The methods that are defined by the user to perform a specific task are called user-defined methods.
Standard Library Methods
The standard library methods are built-in methods in Java that are readily available for use. These standard libraries come along with the Java Class Library (JCL) in a Java archive (*.jar) file with JVM and JRE.
For example,
print() is a method of java.io.PrintSteam. The print("...") method prints the string inside quotation marks.
sqrt() is a method of Math class. It returns the square root of a number.
using the sqrt() method
System.out.print("Square root of 4 is: " + Math.sqrt(4));
*/