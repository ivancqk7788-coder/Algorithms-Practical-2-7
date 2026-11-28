package lr02.lowarray;

import java.util.*;
public class LowArrayApp {
    public static void main(String[] args) {
        LowArray arr=new LowArray(100); long[] values={77,99,44,55,22};
        for(int i=0;i<values.length;i++)arr.setElem(i,values[i]);
        arr.display();System.out.println("Пошук 26: "+arr.find(26));
        arr.delete(55);arr.display();
    }
}
