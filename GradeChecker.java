import java.util.Scanner;
public class GradeChecker {
    
    public static void main  (String args[]){
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter the marks from 0-100");
        int a = scanner.nextInt();
        if (a>100){
            System.out.println("Invalid number");
        }else if (a<0){
            System.out.println("Invalid number");
        }else if (a>89){
            System.out.println("A");
        }else if (a>79){
              System.out.println("B");
        }else if(a>69){
              System.out.println("C");
        } else if (a>59){
              System.out.println("D");
        }else if (a>49){
              System.out.println("E");
        }else {
              System.out.println("Fail");
        }
    }
}
