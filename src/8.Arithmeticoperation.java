import java.util.Scanner;
class Arithmeticoperation {
    public static void main(String []args){
        Scanner input=new Scanner(System.in);
        System.out.println("Welcome to the arithmetic operators");
        System.out.println("please enter the first number: ");
        int first =input.nextInt();
        System.out.println("now please enter the secound number:");
        int secound =input.nextInt();
         int add = first+secound;
        int sub = first-secound;
        int mul = first*secound;
        int div = first/secound;
        int mod= first%secound;
        System.out.println("the addition operator "+add);
        System.out.println("the substraction operator "+sub);
        System.out.println("the multiplication operator "+mul);
        System.out.println("the division operator "+div);
        System.out.println("the modulus  operator "+mod);

    }
}
