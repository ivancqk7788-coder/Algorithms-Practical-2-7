package lr04.evenodd;

import java.util.*;
public class EvenOdd {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);System.out.println("Введіть цілі числа через пробіл:");String line=sc.nextLine().trim();if(line.isEmpty())return;String[] tokens=line.split("\\s+");StackX s=new StackX(tokens.length);for(String t:tokens)s.push(Long.parseLong(t));long[] even=new long[tokens.length],odd=new long[tokens.length];int e=0,o=0;while(!s.isEmpty()){long v=s.pop();if(v%2==0)even[e++]=v;else odd[o++]=v;}System.out.println("Парні: "+Arrays.toString(Arrays.copyOf(even,e)));System.out.println("Непарні: "+Arrays.toString(Arrays.copyOf(odd,o)));
    }
}
