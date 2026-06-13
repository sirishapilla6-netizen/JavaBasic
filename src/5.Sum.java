import java.util.Scanner;
 class Sum {
    public static void main (String[]args){
        Scanner input= new Scanner(System.in);
        System.out.println("welcome to the calculator");
        System.out.println(" please enter the first number:");
        int firstnum = input.nextInt();
        System.out.println(" please enter the secound number:");
        int secoundnum = input.nextInt();
        int sum= firstnum + secoundnum ;
        System.out.println("the total number:" + sum);
    }

}
