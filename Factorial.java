// Online Java Compiler
// Use this editor to write, compile and run your Java code online
import java.util.Scanner;
class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the Number: ");
        int number = sc.nextInt();
        long factorial = 1;
        for(int i=1; i<=number; i++)
        factorial*=i;
        System.out.println("factorial of "+number+" is: "+factorial);
    }
}