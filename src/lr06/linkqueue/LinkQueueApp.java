package lr06.linkqueue;

import java.util.*;
public class LinkQueueApp {
    public static void main(String[] args) {
        LinkQueue q=new LinkQueue();q.insert(10);q.insert(20);q.insert(30);q.displayQueue();System.out.println("Видалено: "+q.remove());q.insert(40);q.displayQueue();while(!q.isEmpty())System.out.print(q.remove()+" ");System.out.println();
    }
}
