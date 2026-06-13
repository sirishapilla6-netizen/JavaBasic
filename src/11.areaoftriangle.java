import java.util.Scanner;
class areaoftriangle {
    public static void main (String[] args){
        Scanner input = new Scanner(System.in);
        System.out.println("enter the area of the trinagle  ");
        int area = input.nextInt();
        System.out.println("enter the length of the triangle");
        int length =input.nextInt();
        int breadth = input.nextInt();
        System.out.println("enter the breadth of the triangle");
        int total_area = length *breadth;
        System.out.println("the total value" +total_area);




    }
}
