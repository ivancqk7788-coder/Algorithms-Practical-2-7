package lr06.linkstack;

import java.util.*;
public class LinkStackApp {
    public static void main(String[] args) {
        LinkStack s=new LinkStack();s.push(1);s.push(2);s.push(3);s.displayStack();s.push(4);s.push(5);s.displayStack();s.pop();s.pop();s.displayStack();
    }
}
