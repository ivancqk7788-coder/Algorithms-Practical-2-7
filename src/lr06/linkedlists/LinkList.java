package lr06.linkedlists;

public class LinkList {
 private Link first;public boolean isEmpty(){return first==null;}public void insertFirst(int id,double dd){Link n=new Link(id,dd);n.next=first;first=n;}
 public Link deleteFirst(){if(isEmpty())throw new IllegalStateException();Link n=first;first=first.next;n.next=null;return n;}
 public Link find(int key){for(Link n=first;n!=null;n=n.next)if(n.iData==key)return n;return null;}
 public Link delete(int key){Link prev=null,n=first;while(n!=null&&n.iData!=key){prev=n;n=n.next;}if(n==null)return null;if(prev==null)first=n.next;else prev.next=n.next;n.next=null;return n;}
 public void display(int count){Link n=first;for(int i=0;i<count&&n!=null;i++,n=n.next)n.displayLink();System.out.println();}public void displayList(){display(Integer.MAX_VALUE);}
}
