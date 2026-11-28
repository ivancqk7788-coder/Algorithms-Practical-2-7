package lr04.vowelconsonant;

import java.util.*;
public class VowelConsonant {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);System.out.print("Введіть рядок: ");String line=sc.nextLine();StackX a=new StackX(line.length()),b=new StackX(line.length());for(char c:line.toCharArray()){if(!Character.isLetter(c))continue;if("аеєиіїоуюяaeiouy".indexOf(Character.toLowerCase(c))>=0)a.push(c);else b.push(c);}System.out.print("Голосні: ");while(!a.isEmpty())System.out.print((char)a.pop());System.out.println();System.out.print("Приголосні: ");while(!b.isEmpty())System.out.print((char)b.pop());System.out.println();
    }
}
