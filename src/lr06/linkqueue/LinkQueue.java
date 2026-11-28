package lr06.linkqueue;

public class LinkQueue {private final FirstLastList list=new FirstLastList();public void insert(long v){list.insertLast(v);}public long remove(){return list.deleteFirst();}public boolean isEmpty(){return list.isEmpty();}public void displayQueue(){list.displayList();}}
