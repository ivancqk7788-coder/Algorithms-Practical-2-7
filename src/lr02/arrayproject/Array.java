package lr02.arrayproject;

import java.util.*;
public class Array {
    public static void main(String[] args) {
        long[] arr = new long[100];
        long[] data = {77,99,44,55,22};
        int nElems = data.length;
        for(int i=0;i<nElems;i++) arr[i]=data[i];
        System.out.println(Arrays.toString(Arrays.copyOf(arr,nElems)));
        long key=22; int j=0;
        while(j<nElems && arr[j]!=key) j++;
        System.out.println(j==nElems ? "Не знайдено" : "Знайдено: "+key);
        key=55; j=0;
        while(j<nElems && arr[j]!=key) j++;
        if(j<nElems){ for(int k=j;k<nElems-1;k++) arr[k]=arr[k+1]; nElems--; }
        System.out.println(Arrays.toString(Arrays.copyOf(arr,nElems)));
    }
}
