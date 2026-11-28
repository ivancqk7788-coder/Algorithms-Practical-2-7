package lr05.thirdletter;

import java.util.*;
public class ThirdLetter {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);System.out.print("Введіть рядок: ");String s=sc.nextLine();Queue q=new Queue(Math.max(1,s.length()/3));for(int i=2;i<s.length();i+=3)q.insert(s.charAt(i));System.out.print("Кожен третій символ: ");while(!q.isEmpty())System.out.print((char)q.remove());System.out.println();
    }
}
