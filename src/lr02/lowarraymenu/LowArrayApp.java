package lr02.lowarraymenu;

import java.util.*;
public class LowArrayApp {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in); LowArray arr=new LowArray(100);
        long[] values={77,99,44,55,22}; for(int i=0;i<values.length;i++)arr.setElem(i,values[i]);
        while(true){
            System.out.println("0 - вихід; 1 - пошук; 2 - видалення; 3 - показ; 4 - мін/макс; 5 - парні/непарні; 6 - заміна непарних");
            if(!sc.hasNextInt())break;int c=sc.nextInt();if(c==0)break;
            try {switch(c){
                case 1:System.out.print("Значення: ");System.out.println("Індекс: "+arr.find(sc.nextLong()));break;
                case 2:System.out.print("Значення: ");System.out.println("Видалено: "+arr.delete(sc.nextLong()));break;
                case 3:arr.display();break;
                case 4:System.out.println("Мін: "+arr.min()+", макс: "+arr.max());break;
                case 5:System.out.println("Парних: "+arr.countEven()+", непарних: "+arr.countOdd());break;
                case 6:System.out.print("Нове значення: ");arr.replaceOdd(sc.nextLong());arr.display();break;
                default:System.out.println("Невідома команда");
            }}catch(IllegalStateException e){System.out.println(e.getMessage());}
        }
    }
}
