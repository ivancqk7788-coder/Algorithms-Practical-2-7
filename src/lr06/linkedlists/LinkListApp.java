package lr06.linkedlists;

import java.util.*;
public class LinkListApp {
    public static void main(String[] args) {
        LinkList list=new LinkList();list.insertFirst(33,5.99);list.insertFirst(38,2.99);list.insertFirst(26,6.99);list.insertFirst(29,4.99);list.displayList();while(!list.isEmpty()){System.out.print("Видалено: ");list.deleteFirst().displayLink();System.out.println();}
        Scanner sc=new Scanner(System.in);System.out.print("Кількість випадкових елементів: ");int n=sc.nextInt();for(int i=0;i<n;i++)list.insertFirst((int)(Math.random()*100),Math.round(Math.random()*1000)/100.0);list.displayList();System.out.print("Скільки показати: ");list.display(sc.nextInt());System.out.print("Ключ пошуку: ");Link found=list.find(sc.nextInt());if(found==null)System.out.println("Не знайдено");else{found.displayLink();System.out.println();}System.out.print("Ключ видалення: ");System.out.println(list.delete(sc.nextInt())==null?"Не знайдено":"Видалено");list.displayList();
    }
}
