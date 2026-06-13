import java.util.Scanner;
class bitwisexor {
    public static void main(String[]args){
        Scanner input= new Scanner(System.in);
        System.out.println("welcome to check the bitwise xor operator:");
        System.out.println("enter the first number:");
        int first =input.nextInt();
        System.out.println("enter the secound number:");
        int secound = input.nextInt();
        int result =first|secound;
        System.out.println("result is:"+result);
    }
}
