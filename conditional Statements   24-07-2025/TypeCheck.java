class TypeChek{
    public static void main(String[] args){
        char ch = '@';
        
        if((ch >= 'A' && ch <='Z') || (ch >= 'a' && ch <='z')){
            System.out.println("It is a letter");
        }else if(ch >='0' && ch <='9'){
            System.out.println("It is a digit");
        }else{
            System.out.println("It is a special cahracter");
        }
    }
}

