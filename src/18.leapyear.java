import java.util.Scanner;
 class leapyear {
     public static void main (String[]args){
         Scanner input = new Scanner(System.in);
         System.out.println("Welcome to leap year calculation:/n");
         System.out.println("enter your leap year number:");
         int year = input.nextInt();
         if (year%400==0){
             System.out.println("the given number is leap year:");

         }
         else if (year%100==0){
             System.out.println("the given number is not a leap year:");

         }
         else if (year%4==0){
             System.out.println("the given number is leap year");
         }
         else{
             System.out.println("the given number is not a leap year:");
         }
     }
}
