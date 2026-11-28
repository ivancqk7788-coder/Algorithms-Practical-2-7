package lr06.linkstack;

public class LinkList {private Link first;public boolean isEmpty(){return first==null;}public void insertFirst(long dd){Link n=new Link(dd);n.next=first;first=n;}public long deleteFirst(){if(isEmpty())throw new IllegalStateException();long v=first.dData;first=first.next;return v;}public void displayList(){for(Link n=first;n!=null;n=n.next)n.displayLink();System.out.println();}}
