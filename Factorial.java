import java.util.Scanner;
public class Factorial{
    public static void main(String[] args){
        Scanner cat = new Scanner(System.in);
        System.out.println("Enter your number:");
        int num =cat.nextInt();
        int factorial=1;
        for(int i=1;i<=num;++i){
            factorial= factorial * i;
        
        }
        System.out.println("Factorail of given number "+num+" is: "+ factorial);
    }
}