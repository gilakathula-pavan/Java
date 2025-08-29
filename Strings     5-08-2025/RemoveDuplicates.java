import java.util.Scanner;

public class RemoveDuplicates {
    public static void main(String[] arsg){
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a String:");
        String input = sc.nextLine();

        StringBuilder result = new StringBuilder();
        
        for (int i=0;i< input.length();i++){
            char ch = input.charAt(i);

            if (result.indexOf(String.valueOf(ch)) == -1) {
                result.append(ch);
        }
    }
    System.out.println("String without duplicates: " + result);

        sc.close();
    }
}

