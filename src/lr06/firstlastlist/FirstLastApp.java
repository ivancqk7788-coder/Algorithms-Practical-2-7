package lr06.firstlastlist;

import java.util.*;
public class FirstLastApp {
    public static void main(String[] args) {
        FirstLastList list=new FirstLastList();list.insertFirst(3);list.insertFirst(2);list.insertFirst(1);list.displayList();list.insertLast(4);list.insertLast(5);list.insertLast(6);list.displayList();list.deleteFirst();list.deleteFirst();list.displayList();list.replaceLast(60);list.displayList();list.insertAfter(4,45);list.insertAfter(60,70);list.displayList();
    }
}
