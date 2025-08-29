import java.util.Scanner;

public class CountVowCon {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a string:");
        String input = sc.nextLine();

        String lowerCaseStr = input.toLowerCase();

        int vowels = 0;
        int consonants = 0;

        for(int i = 0;i<lowerCaseStr.length(); i++){
            char ch = lowerCaseStr.charAt(i);

            if(ch=='a' || ch == 'e' || ch=='i' || ch == 'o' || ch == 'u'){
                vowels++;
            }else if (ch >= 'a' && ch <= 'z'){
                consonants++;
            }

        }

        System.out.println("vowels: " + vowels);
        System.out.println("consonants: " + consonants);
    }
}
