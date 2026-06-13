import java.util.Scanner;
class checkno {
    public static void main(String[]args){
        Scanner input = new  Scanner(System.in);
        System.out.println("enter a number :");
        System.out.println("check it  positive or negative or zero");
        int num= input.nextInt();
        if (num>=0){
            System.out.println("enter a number:" +num+" is positive" );
        }
         else if (num<=0){
            System.out.println("enter a number: "+num+" is negative");
        }
         else{
             System.out.println("enter the number:"+num+ " value is zero ");
        }
    }
}
