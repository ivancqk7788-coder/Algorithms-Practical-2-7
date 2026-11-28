package lr04.reverse;

public class Reverser {private final String input;public Reverser(String s){input=s;}public String doRev(){StackX s=new StackX(input.length());for(char c:input.toCharArray())s.push(c);StringBuilder b=new StringBuilder();while(!s.isEmpty())b.append((char)s.pop());return b.toString();}}
