import java.util.Scanner;
public class Fibanocci{
    public static void main(String[] args){
        Scanner cat = new Scanner(System.in);
        System.out.println("Enter a number");
        int num=cat.nextInt();
        int firstterm=0,secondterm=1;
        for(int i=0;i<=num;++i){
            int nextterm=firstterm+secondterm;
            firstterm=secondterm;
            secondterm=nextterm;
            System.out.print(firstterm + ",");
        }
    }
}