import java.util.*;
import java.util.Scanner;

public class Calculator 
{   
    public static void add(int a, int b)
    {
        System.out.println(a+b);
    } 

    public static void sub(int a, int b)
    {
        System.out.println(a-b);
    } 

    public static void multiply(int a, int b)
    {
        System.out.println(a*b);
    } 

    public static void divide(int a, int b)
    {
        System.out.println(a/b);
    } 


    public static void main (String args[])
    {
        Scanner sc = new Scanner (System.in);
        while(true)
        {
        System.out.println("1.Addition \n2.Subraction \n3.Multiplication \nDivision \nEnter your Choice:");
        int c = sc.nextInt();

        System.out.println("Enter the Number 1 :");
        int a = sc.nextInt();

        System.out.println("Enter the Number 2 :");
        int b = sc.nextInt();
        
        switch(c)
        {
            case 1 : add(a,b);
                     break;
            case 2 : sub(a,b);
                     break;
            case 3 : multiply(a,b);
                     break;
            case 4 : divide(a,b);
                     break;
            default : System.out.println("Invalid CHOICE !");
                      return ;
        }
        }
    }

    
}