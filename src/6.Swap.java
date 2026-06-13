import java.util.Scanner;
class Swap {
    public static void main (String[] args ){
        Scanner input = new Scanner(System.in);
        System.out.println("enter the number value a is:");
        int a = input.nextInt();
        System.out.println("enter the number value b is :");
        int b = input.nextInt();
        int c = a;
        a = b;
        b = c;
        System.out.println("the swapping of te number is:");
        System.out.println("the value of the a is:" +a );
        System.out.println("the value of the b is :" +b);


    }
}
