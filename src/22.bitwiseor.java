import java.util.Scanner;
class bitwiseor {
    public static void main(String[]args){
        Scanner input = new Scanner(System.in);
        System.out.println("showcasing the bitwiseor operator /N");
        System.out.println("the first value of the or operartior");
        int first =input.nextInt();
        System.out.println("the secound number of the birwise or is: ");
        int secound = input.nextInt();
        int result = first| secound;
        System.out.println("the result of the opeartor is"+result);
    }
}
