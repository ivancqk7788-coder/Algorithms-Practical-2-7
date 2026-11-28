package lr06.firstlastlist;

public class FirstLastList {
 private Link first,last;public boolean isEmpty(){return first==null;}
 public void insertFirst(long dd){Link n=new Link(dd);n.next=first;if(isEmpty())last=n;else first.previous=n;first=n;}
 public void insertLast(long dd){Link n=new Link(dd);n.previous=last;if(isEmpty())first=n;else last.next=n;last=n;}
 public long deleteFirst(){if(isEmpty())throw new IllegalStateException();long v=first.dData;first=first.next;if(first==null)last=null;else first.previous=null;return v;}
 public boolean replaceLast(long value){if(isEmpty())return false;last.dData=value;return true;}
 public Link find(long key){for(Link n=first;n!=null;n=n.next)if(n.dData==key)return n;return null;}
 public boolean insertAfter(long key,long value){Link n=find(key);if(n==null)return false;Link added=new Link(value);added.previous=n;added.next=n.next;if(n.next==null)last=added;else n.next.previous=added;n.next=added;return true;}
 public void displayList(){for(Link n=first;n!=null;n=n.next)n.displayLink();System.out.println();}
}
