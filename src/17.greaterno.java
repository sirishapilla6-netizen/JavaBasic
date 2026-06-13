import java.util.Scanner;
 class greaterno {
    public static void main (String[]args){
        Scanner input =new Scanner(System.in);
        System.out.println("enter your first number:");
        int  first = input.nextInt();
        System.out.println("enter your secound number:");
        int secound = input.nextInt();
        System.out.println("enter your third number:");
        int third =input.nextInt();
        if(first>secound && first>third) {
            System.out.println(first + "  thefirst number is greatest");
        }
            else if(secound>first && secound>third){
                System.out.println(secound+"the secound id the greatest number");
            }
             else  {
                    System.out.println( third + "the third number is the greatest number");

        }

    }
}