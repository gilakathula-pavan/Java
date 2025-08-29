public class ExSwitchGrade{
    public static void main(String[] args){
        char Grade = 'C';
        switch(Grade){
            case 'A':
                System.out.println("Excellent");
                break;
            case 'B':
                System.out.println("Good");
                break;
            case 'C':
                System.out.println("Better");
                break;
            case 'D':
                System.out.println("Average");
                break;
            case 'F':
                System.out.println("Fail");
                break;
            default:
            System.out.println("Invalid... please enter valid grade...");
        }
    }
}

