
import java.util.Scanner;

public class greatest3{
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int a=s.nextInt(),b=s.nextInt(),c=s.nextInt();
        if(a>b && a>c){
            System.err.println("a is greater");
        }
        else if(b>c){
            System.out.println("b is greater");
        }
        else{
            System.out.println("c is greater");
        }
    }
}