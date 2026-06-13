import java.util.Scanner;
class percentageinterest {
    public static void main (String[] args){
        Scanner input = new Scanner(System.in);
        System.out.println("Welcome to simple interest calculation");
        System.out.println("please enter your principle amount rs");
        int principle = input.nextInt();
        System.out.println("enter the value of the principle:");
        float rate = input.nextInt();
        System.out.println("enter the value of the rate:");
        float year = input.nextInt();
        System.out.println("enter the value of the year :");
        float total = (principle*rate*year)/100;
        System.out.println("the final value of the simple interest :");
    }
}
