import java.util.Scanner;

public class palin{
    public static void main(String []args){
        Scanner s =new Scanner(System.in);
        String str = s.nextLine();
        char c[] = str.toCharArray();

        for(int i=0,j=c.length-1;i<j;i++,j--){
            if(c[i]!=c[j]){
                System.out.print("Not a Palindrome");
                return;
            }
        }

        System.out.print("Palindrome");
    }
}