package lr05.queuenocounter;

import java.util.*;
public class QueueApp {
    public static void main(String[] args) {
        Queue q=new Queue(5);for(long v:new long[]{10,20,30,40})q.insert(v);q.remove();q.remove();q.remove();for(long v:new long[]{50,60,70,80})q.insert(v);q.show();while(!q.isEmpty())System.out.print(q.remove()+" ");System.out.println();q.insert(100);q.show();q.clear();System.out.println("Порожня: "+q.isEmpty());
    }
}
