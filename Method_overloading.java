class MethodOverloadig{

    void display(int a){
        System.out.println("Integer method called: "+a);
    }
    void display(int a,int b){
        System.out.println("String method called: "+b);
    }   
    public static void main(String[] agrs)
    {
        MethodOverloadig obj=new MethodOverloadig();
        obj.display(5);
        obj.display(5,10);
    }
}
/* 
____Important Points____
Two or more methods can have the same name inside the same class if they accept different arguments. This feature is known as method overloading.
Method overloading is achieved by either:
changing the number of arguments.
or changing the data type of arguments.
It is not method overloading if we only change the return type of methods. There must be differences in the number of parameters.
*/