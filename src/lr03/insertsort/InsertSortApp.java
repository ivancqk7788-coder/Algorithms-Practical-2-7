package lr03.insertsort;

import java.util.*;
public class InsertSortApp {
    public static void main(String[] args) {
        ArrayIns a=new ArrayIns(100);for(long v:new long[]{77,99,44,55,22,88,11,13,42})a.insert(v);a.display();a.insertionSort();a.display();System.out.println("Медіана: "+a.median());a.swapMedianWithLast();a.display();
    }
}
