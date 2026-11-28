package lr05.priorityq;

import java.util.*;
public class PriorityQApp {
    public static void main(String[] args) {
        PriorityQ q=new PriorityQ(5);for(long v:new long[]{30,50,10,40,20})q.insert(v);while(!q.isEmpty())System.out.print(q.remove()+" ");System.out.println();
    }
}
