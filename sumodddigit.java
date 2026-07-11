import java.util.Scanner;
public class sumodddigit{
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int n= s.nextInt(),c=0;
        while(n>0){
            int r=n%10;
            if(r%2!=0){
                c++;
            }
            n=n/10;
        }
        System.out.print(c);
    }
}