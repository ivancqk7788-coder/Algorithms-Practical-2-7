package lr05.priorityq;

public class PriorityQ {
 private final long[] a;private int nItems;
 public PriorityQ(int s){a=new long[s];}public boolean isEmpty(){return nItems==0;}public boolean isFull(){return nItems==a.length;}
 public void insert(long item){if(isFull())throw new IllegalStateException();int j=nItems-1;while(j>=0&&a[j]<item){a[j+1]=a[j];j--;}a[j+1]=item;nItems++;}
 public long peekMin(){if(isEmpty())throw new IllegalStateException();return a[nItems-1];}public long remove(){long v=peekMin();nItems--;return v;}
}
