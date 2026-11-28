package lr05.deque;

public class Deque {
 private final long[] a;private int front,size;
 public Deque(int n){a=new long[n];}public boolean isEmpty(){return size==0;}public boolean isFull(){return size==a.length;}
 public void insertLeft(long v){if(isFull())throw new IllegalStateException();front=(front+a.length-1)%a.length;a[front]=v;size++;}
 public void insertRight(long v){if(isFull())throw new IllegalStateException();a[(front+size)%a.length]=v;size++;}
 public long removeLeft(){if(isEmpty())throw new IllegalStateException();long v=a[front];front=(front+1)%a.length;size--;return v;}
 public long removeRight(){if(isEmpty())throw new IllegalStateException();return a[(front+--size)%a.length];}
 public void show(){for(int i=0;i<size;i++)System.out.print(a[(front+i)%a.length]+" ");System.out.println();}
}
