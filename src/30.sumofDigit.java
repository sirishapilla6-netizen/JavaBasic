import java.util.Scanner;
public class sumofDigit {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.println("welcome to calculate the digit");
        System.out.println(" please enter a number");
        int num= input.nextInt();
        int sum=sumofdigit(num);
        System.out.println("Sum of digits is:");
    }
    public static  int sumofdigit(int num){
        int sum = 0;
        while (num>=0){
            sum+=num%10;
            num/=10;
        }
        return sum;
    }
}
