package lr05.queuenocounter;

public class Queue {
 private final long[] a;private int front,rear;
 public Queue(int s){a=new long[s+1];}public boolean isEmpty(){return front==rear;}public boolean isFull(){return (rear+1)%a.length==front;}public int size(){return (rear-front+a.length)%a.length;}
 public void insert(long j){if(isFull())throw new IllegalStateException();a[rear]=j;rear=(rear+1)%a.length;}public long peekFront(){if(isEmpty())throw new IllegalStateException();return a[front];}public long remove(){long v=peekFront();front=(front+1)%a.length;return v;}public void clear(){front=rear=0;}public void show(){for(int i=front;i!=rear;i=(i+1)%a.length)System.out.print(a[i]+" ");System.out.println();}
}
