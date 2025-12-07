package Corejava;

interface Employee{
    void printName();
}

public class LambdaExpression {
    public static void main(String[] args) {
        Employee e1=()->{
            System.out.println("Priyesh");
        };
        e1.printName();
    }
}
