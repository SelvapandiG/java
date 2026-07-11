
import java.util.Scanner;

public class anagram{
    public static void main(String[] args){
        Scanner s = new Scanner(System.in);
        String str1 = s.nextLine(),str2 = s.nextLine();
        char a[]=str1.toCharArray();
        char b[]=str2.toCharArray();
        int freq[]=new int[127];
        if(a.length==b.length){
            for(int i=0;i<a.length;i++){
                freq[a[i]]++;
                freq[b[i]]--;
            }
            for(int i=0;i<127;i++){
                if(freq[i]!=0){
                    System.out.println("Not Anagram");
                    return;
                }
            }
            System.out.println("Anagram");
        }
    }
}