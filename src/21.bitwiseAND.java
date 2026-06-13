import java.util.Scanner;
class bitwiseAND {
    public static void main(String[]args){
        Scanner input=new Scanner(System.in);
        System.out.println("welcome to  check the bitwiseand /N ");
        System.out.println("the bitwise operater of the somenumber");
        int first =input.nextInt();
        System.out.println("the bitwise of the another operator number:");
        int secound = input.nextInt();
        int  operator = first & secound;
        System.out.println("after applying the opearatoe to check the number" +operator);


    }
}
