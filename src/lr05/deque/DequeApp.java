package lr05.deque;

import java.util.*;
public class DequeApp {
    public static void main(String[] args) {
        Deque q=new Deque(5);q.insertRight(20);q.insertLeft(10);q.insertRight(30);q.show();System.out.println(q.removeLeft());System.out.println(q.removeRight());q.insertLeft(5);q.insertLeft(1);q.insertRight(40);q.show();while(!q.isEmpty())System.out.print(q.removeLeft()+" ");System.out.println();
    }
}
