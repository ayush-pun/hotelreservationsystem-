package prac;

public class Throws {
    public static void divisionDemo(int dividend ,int divisor) throws ArithmeticException{
        System.out.println("the result is : "+dividend/divisor);
    }
    static void main() {
        divisionDemo(10,0);
    }
}
