package lr04.reverse;

import java.util.*;
public class ReverseApp {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);while(true){System.out.print("Рядок (порожній - вихід): ");if(!sc.hasNextLine())break;String input=sc.nextLine();if(input.isEmpty())break;System.out.println("Навпаки: "+new Reverser(input).doRev());}
    }
}
