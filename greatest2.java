import java.util.Scanner;
public class greatest2{
    public static void main(String[] args){
        Scanner s=new Scanner(System.in);
        int a=s.nextInt(),b=s.nextInt();
        if(a>b){
            System.out.println("a is greatest");
        }
        else if(b>a){
            System.out.println("b is greatest");
        }
        else{
            System.err.println("equal");
        }
    }
}