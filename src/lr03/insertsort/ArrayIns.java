package lr03.insertsort;

import java.util.Arrays;
public class ArrayIns {
    private final long[] a;
    private int nElems;
    public ArrayIns(int max){a=new long[max];}
    public void insert(long value){a[nElems++]=value;}
    public void display(){System.out.println(Arrays.toString(Arrays.copyOf(a,nElems)));}
    private void swap(int i,int j){long t=a[i];a[i]=a[j];a[j]=t;}
    public void insertionSort(){long comparisons=0,copies=0;for(int out=1;out<nElems;out++){long temp=a[out];copies++;int in=out;while(in>0){comparisons++;if(a[in-1]<=temp)break;a[in]=a[in-1];copies++;in--;}a[in]=temp;copies++;}System.out.println("Порівнянь: "+comparisons+", копіювань: "+copies);}
    public long median(){if(nElems==0)throw new IllegalStateException();return a[(nElems-1)/2];}
    public void swapMedianWithLast(){swap((nElems-1)/2,nElems-1);}
}
