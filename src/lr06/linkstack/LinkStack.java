package lr06.linkstack;

public class LinkStack {private final LinkList theList=new LinkList();public void push(long j){theList.insertFirst(j);}public long pop(){return theList.deleteFirst();}public boolean isEmpty(){return theList.isEmpty();}public void displayStack(){System.out.print("Стек: ");theList.displayList();}}
