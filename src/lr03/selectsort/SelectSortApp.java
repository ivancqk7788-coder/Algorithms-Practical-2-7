package lr03.selectsort;

import java.util.*;
public class SelectSortApp {
    public static void main(String[] args) {
        ArraySel a=new ArraySel(100);for(long v:new long[]{77,99,44,55,22,88,11,13,44,44})a.insert(v);a.display();a.selectSort();a.display();System.out.println("Мода: "+a.moda());
    }
}
