package lr03.selectsort;

import java.util.Arrays;
public class ArraySel {
    private final long[] a;
    private int nElems;
    public ArraySel(int max){a=new long[max];}
    public void insert(long value){a[nElems++]=value;}
    public void display(){System.out.println(Arrays.toString(Arrays.copyOf(a,nElems)));}
    private void swap(int i,int j){long t=a[i];a[i]=a[j];a[j]=t;}
    public void selectSort(){for(int i=0;i<nElems-1;i++){int min=i;for(int j=i+1;j<nElems;j++)if(a[j]<a[min])min=j;swap(i,min);}}
    public long moda(){if(nElems==0)throw new IllegalStateException();long mode=a[0];int best=1,count=1;for(int i=1;i<nElems;i++){count=a[i]==a[i-1]?count+1:1;if(count>best){best=count;mode=a[i];}}return mode;}
}
