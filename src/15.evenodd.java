import java.util.Scanner;
class evenodd {
    public static void main(String[]args){
        Scanner input =new Scanner (System.in);
        System.out.println(" please enter the number:");
        int even =input.nextInt();
        if (even%2==0){
            System.out.println("the giiven number is even ");
        } else{
            System.out.println(("the given number is odd:"));
        }
    }
}
