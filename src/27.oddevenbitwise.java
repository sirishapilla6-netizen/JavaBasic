import java.util.Scanner;
class oddevenbitwise {
    public static void main(String[]args) {
        Scanner input = new Scanner(System.in);
        System.out.println("enter the values of the two numbers:");
        System.out.println("enter the value of the first number:");
        int first = input.nextInt();
        System.out.println("enter the value of the secound operand");
        int secound = input.nextInt();
        if ((first & 1) == 1) {
        System.out.println("it is a odd number:");
    }    else{
        System.out.println("it is a even number");
    }
    }
}
