package lr04.vowelconsonant;

public class StackX {
    private final long[] stackArray;private int top=-1;
    public StackX(int s){stackArray=new long[s];}
    public boolean isEmpty(){return top==-1;}
    public boolean isFull(){return top==stackArray.length-1;}
    public void push(long j){if(isFull())throw new IllegalStateException("Стек повний");stackArray[++top]=j;}
    public long pop(){if(isEmpty())throw new IllegalStateException("Стек порожній");return stackArray[top--];}
    public long peek(){if(isEmpty())throw new IllegalStateException("Стек порожній");return stackArray[top];}
}
