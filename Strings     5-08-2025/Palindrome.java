import java.util.Scanner;

public class Palindrome {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a string:");
        String input = sc.nextLine();

        String lowerCaseStr = input.toLowerCase();

        String reversedStr = new StringBuilder(lowerCaseStr).reverse().toString();

        if(lowerCaseStr.equals(reversedStr)){
            System.out.println("Palindrome");
        }else{
            System.out.println("Not Palindrome");
        }
        sc.close();
    }
}
