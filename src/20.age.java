import java.util.Scanner;
class age {
    public static void main(String[]args){
        Scanner input= new Scanner(System.in);
        System.out.println(" Age of the paticular person:");
        int age = input.nextInt();
        if (age <=13){
            System.out.println("the person belongs to child:");
        }else if ( age >=20){
            System.out.println("the person belong to the teenager:");
        }else if (age>=60){
            System.out.println("the person belong  to the  seniors");
        }else if (age<60){
            System.out.println("the person belong to the adult");
        }
    }
}
