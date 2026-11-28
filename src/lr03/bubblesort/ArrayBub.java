package lr03.bubblesort;

import java.util.Arrays;
public class ArrayBub {
    private final long[] a;
    private int nElems;
    public ArrayBub(int max){a=new long[max];}
    public void insert(long value){a[nElems++]=value;}
    public void display(){System.out.println(Arrays.toString(Arrays.copyOf(a,nElems)));}
    private void swap(int i,int j){long t=a[i];a[i]=a[j];a[j]=t;}
    public void bubbleSort(boolean ascending){for(int out=nElems-1;out>0;out--)for(int in=0;in<out;in++)if(ascending?a[in]>a[in+1]:a[in]<a[in+1])swap(in,in+1);}
    public void shakerSort(){int l=0,r=nElems-1;while(l<r){for(int i=l;i<r;i++)if(a[i]>a[i+1])swap(i,i+1);r--;for(int i=r;i>l;i--)if(a[i-1]>a[i])swap(i-1,i);l++;}}
    public void oddEvenSort(){boolean changed;do{changed=false;for(int start=0;start<2;start++)for(int i=start;i+1<nElems;i+=2)if(a[i]>a[i+1]){swap(i,i+1);changed=true;}}while(changed);}
    public void combSort(){int gap=nElems;boolean changed=true;while(gap>1||changed){gap=Math.max(1,(int)(gap/1.247));changed=false;for(int i=0;i+gap<nElems;i++)if(a[i]>a[i+gap]){swap(i,i+gap);changed=true;}}}
}
