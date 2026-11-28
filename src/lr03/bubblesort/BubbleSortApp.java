package lr03.bubblesort;

import java.util.*;
public class BubbleSortApp {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);System.out.print("Розмір масиву: ");int n=sc.nextInt();if(n<1)return;
        long[] data=new long[n];Random r=new Random();for(int i=0;i<n;i++)data[i]=r.nextInt(Math.max(1,n));
        System.out.println("Початковий: "+Arrays.toString(data));
        System.out.print("1 - зростання, 2 - спадання: ");boolean asc=sc.nextInt()!=2;
        for(int method=0;method<4;method++){ArrayBub a=new ArrayBub(n);for(long v:data)a.insert(v);
            switch(method){case 0:System.out.print("Бульбашкове: ");a.bubbleSort(asc);break;case 1:System.out.print("Шейкерне: ");a.shakerSort();break;case 2:System.out.print("Парне-непарне: ");a.oddEvenSort();break;case 3:System.out.print("Гребінцем: ");a.combSort();break;}a.display();
        }
    }
}
