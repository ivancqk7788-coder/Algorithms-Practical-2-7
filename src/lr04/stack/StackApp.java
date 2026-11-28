package lr04.stack;

import java.util.*;
public class StackApp {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);System.out.print("Кількість чисел: ");int n=sc.nextInt();if(n<0)return;StackX s=new StackX(n);System.out.println("Введіть числа:");for(int i=0;i<n;i++)s.push(sc.nextLong());System.out.print("Скільки вивести: ");int k=sc.nextInt();for(int i=0;i<k&&!s.isEmpty();i++)System.out.print(s.pop()+" ");System.out.println();
    }
}
