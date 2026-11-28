package lr04.letternumber;

import java.util.*;
public class LetterNumber {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);System.out.print("Введіть рядок: ");String line=sc.nextLine();StackX a=new StackX(line.length()),b=new StackX(line.length());for(char c:line.toCharArray()){if(Character.isDigit(c))a.push(c);else b.push(c);}System.out.print("Цифри: ");while(!a.isEmpty())System.out.print((char)a.pop());System.out.println();System.out.print("Символи: ");while(!b.isEmpty())System.out.print((char)b.pop());System.out.println();
    }
}
