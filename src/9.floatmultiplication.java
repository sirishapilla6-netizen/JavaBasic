import java.util.Scanner;
class floarmultiplication{
    public static void main(String[]args){
        Scanner input=new Scanner(System.in);
        System.out.println("Welcome to the floar multiplication");
        System.out.println("please enter the first number:");
        double first =input.nextDouble();
        System.out.println("please enter the secound number:");
        double secound =input.nextDouble();
        double multiplication=first*secound;
        System.out.println("\n result is :"+multiplication);

    }
}