import java.util.Scanner;

public class calculator {

    public static void main(String[] args){
        int a;
        int b;
        String op;
        int result=0;

        try (Scanner scan = new Scanner(System.in)) {
            System.out.println("Enter the first number: ");
        a= scan.nextInt();

        System.out.println("Enter the second number: ");
        b = scan.nextInt();

        System.out.println("Please choose an operation: -/+/x/÷");
        op = scan.next();
        }
        
        if(op.equalsIgnoreCase("x") || op.equalsIgnoreCase("*")){
            result = a*b;
        }else if(op.equalsIgnoreCase("-")){
            result = a - b;
        }else if(op.equalsIgnoreCase("+")){
            result = a + b;
        }else if(op.equalsIgnoreCase("÷") || op.equalsIgnoreCase("/")){
            result = a/b;
        }

        System.out.println("Result:" + a + " " + op + " " + b + " = " + result);
    }
    
}

