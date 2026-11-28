package lr05.thirdletter;

public class Queue {
 private final long[] a; private int front=0,rear=-1,nItems=0;
 public Queue(int s){a=new long[s];}
 public void insert(long j){if(isFull())throw new IllegalStateException();rear=(rear+1)%a.length;a[rear]=j;nItems++;}
 public long remove(){long v=peekFront();front=(front+1)%a.length;nItems--;return v;}
 public long peekFront(){if(isEmpty())throw new IllegalStateException();return a[front];}
 public boolean isEmpty(){return nItems==0;}public boolean isFull(){return nItems==a.length;}public int size(){return nItems;}
 public void clear(){front=0;rear=-1;nItems=0;}
 public void show(){System.out.print("[");for(int i=0;i<nItems;i++){if(i>0)System.out.print(", ");System.out.print(a[(front+i)%a.length]);}System.out.println("]");}
}
