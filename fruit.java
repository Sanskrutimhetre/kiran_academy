package operators.loops.assignment;

import java.util.Scanner;

public class fruit {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int number;
        System.out.println("enter the number");
        number=sc.nextInt();
        if (number%3==0) {
            System.out.println("Mango");
            
            
        }
        else if (number%5==0) {
            System.out.println("Apple");
            
        }
        else if (number%3==0 && number%5==0) {
            System.out.println("Mango And Apple");
            
        }
        else{
            System.out.println(number);
        }
    }
    
}
