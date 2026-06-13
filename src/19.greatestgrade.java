import java.util.Scanner;
class greatestgrade {
    public static void main(String[]args){
        Scanner input= new Scanner(System.in);
        System.out.println("enter your grades /n");
        float grade = input.nextFloat();
        if (grade>=90){
            System.out.println("the given number is got the grade: A ");
        } else if (grade>=80){
            System.out.println("the given number is got the grade: B");

        } else if (grade>=70){
            System.out.println("the given number is got the grade: C");

        }else if (grade>=60){
            System.out.println("the given number is got the grade: D");

        }else if (grade>=50){
            System.out.println("the given number is got the grade: E");

        }else if (grade>=40){
            System.out.println("the given number is got the grade: E+");

        }else if (grade>=30){
            System.out.println("the given number is got the grade: FAIL");

        }

    }



}
