public class ExSwitch{
    public static void main(String[] args){
        char vowel = 'B';
        switch(vowel){
            case 'a':
                System.out.println("its a Vowel");
                break;
            case 'e':
                System.out.println("its a Vowel");
                break;
            case 'i':
                System.out.println("its a Vowel");
                break;
            case 'o':
                System.out.println("its a Vowel");
                break;
            case 'u':
                System.out.println("its a Vowel");
                break;
            default:
            if(vowel >='a' && vowel <='z'){
                System.out.println("Ita a consonant");
            }else{
                System.out.println("Inavalid input... Should be in Case sensitive");
            }
        }
   }
}

