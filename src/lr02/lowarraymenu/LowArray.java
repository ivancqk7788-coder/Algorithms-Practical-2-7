package lr02.lowarraymenu;

import java.util.Arrays;
public class LowArray {
    private final long[] a;
    private int nElems;
    public LowArray(int size) { a=new long[size]; }
    public void setElem(int index,long value) { if(index<0 || index>nElems || index>=a.length) throw new IndexOutOfBoundsException(); a[index]=value; if(index==nElems)nElems++; }
    public long getElem(int index) { if(index<0 || index>=nElems) throw new IndexOutOfBoundsException(); return a[index]; }
    public int size(){return nElems;}
    public int find(long value){for(int i=0;i<nElems;i++)if(a[i]==value)return i;return -1;}
    public int delete(long value){int k=0; for(int i=0;i<nElems;i++)if(a[i]!=value)a[k++]=a[i]; int removed=nElems-k;nElems=k;return removed;}
    public void display(){System.out.println(Arrays.toString(Arrays.copyOf(a,nElems)));}
    public long min(){if(nElems==0)throw new IllegalStateException("Масив порожній");long v=a[0];for(int i=1;i<nElems;i++)v=Math.min(v,a[i]);return v;}
    public long max(){if(nElems==0)throw new IllegalStateException("Масив порожній");long v=a[0];for(int i=1;i<nElems;i++)v=Math.max(v,a[i]);return v;}
    public int countEven(){int k=0;for(int i=0;i<nElems;i++)if(a[i]%2==0)k++;return k;}
    public int countOdd(){return nElems-countEven();}
    public void replaceOdd(long value){for(int i=0;i<nElems;i++)if(a[i]%2!=0)a[i]=value;}
}
