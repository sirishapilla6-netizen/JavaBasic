import java.util.Scanner;

class Fahran {
    public static void main (String[] args){
        Scanner input = new Scanner(System.in);
        System.out.println("Welcome to the fahranheat calculator:");
        System.out.println("Enter  your temperature in fah:");
        float fah = input.nextInt();
        float cel = (fah - 32)*5/9;
        System.out.println("your temperature is:" +cel+ "c");
    }
}
