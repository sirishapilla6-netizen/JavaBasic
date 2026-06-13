import java.util.Scanner;
 class rectangle {
    public static void main (String[] args){
        Scanner input = new Scanner(System.in);
        System.out.println(" the perimeter of the rectangle");
        int a = input.nextInt();
        int b = input.nextInt();
        int c = input.nextInt();
        int d = input.nextInt();
        System.out.println("the perimeter of the rectange:" +(a+b+c+d));
    }
}
