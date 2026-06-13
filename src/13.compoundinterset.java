import java.util.Scanner;
import java.lang.Math;
 class compoundinterset {
     public static void main(String[]args){
         Scanner input  = new Scanner(System.in);
         System.out.println("welcome to the compound interest calculation");
         System.out.println("enter the value of the perimeter");
         int principle =input.nextInt();
         System.out.println("enter the value of the time");
         float year =input.nextFloat();
         System.out.println("enter the value of the rate:");
         float rate = input.nextFloat();
         double compoundinterest = (principle*(Math.pow((1+rate/100),year)));
         System.out.println("the value of the calue of the compount interestis:"+compoundinterest);

     }
 }
