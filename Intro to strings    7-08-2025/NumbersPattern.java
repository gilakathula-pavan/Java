public class NumbersPattern {
    public static void main(String[] args) {
        int n = 15;   
        int num = 1;  

        for (int i = 1; num <= n; i++) {   
            for (int j = 1; j <= i && num <= n; j++) {  
                System.out.print(num + " ");
                num++;
            }
            System.out.println();  
        }
    }
}
