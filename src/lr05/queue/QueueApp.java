package lr05.queue;

import java.util.*;
public class QueueApp {
    public static void main(String[] args) {
        Queue q=new Queue(5);for(long v:new long[]{10,20,30,40})q.insert(v);q.remove();q.remove();q.remove();for(long v:new long[]{50,60,70,80})q.insert(v);q.show();while(!q.isEmpty())System.out.print(q.remove()+" ");System.out.println();
        Scanner sc=new Scanner(System.in);System.out.print("Кількість чисел: ");int n=sc.nextInt();if(n<0)return;q=new Queue(Math.max(1,n));System.out.println("Введіть числа:");for(int i=0;i<n;i++)q.insert(sc.nextLong());q.show();
        System.out.print("Розмір випадкової черги: ");int m=sc.nextInt();if(m<0)return;q=new Queue(Math.max(1,m));for(int i=0;i<m;i++)q.insert((long)(Math.random()*100));q.show();System.out.print("Скільки витягти: ");int k=sc.nextInt();for(int i=0;i<k&&!q.isEmpty();i++)System.out.print(q.remove()+" ");System.out.println();q.show();q.clear();System.out.print("Після clear: ");q.show();
    }
}
