package lr07.binarytree;

import java.util.*;
public class TreeApp {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);Tree tree=new Tree();for(int key:new int[]{50,25,75,12,37,62,87})tree.insert(key,key/10.0);tree.displayTree();
        while(true){System.out.println("0 - вихід; 1 - нове дерево; 2 - додати; 3 - пошук; 4 - видалити; 5 - обхід; 6 - мін/макс; 7 - показ дерева");if(!sc.hasNextInt())break;int c=sc.nextInt();if(c==0)break;switch(c){
        case 1:tree=new Tree();System.out.println("Створено порожнє дерево");break;
        case 2:System.out.print("Ключ і значення: ");tree.insert(sc.nextInt(),sc.nextDouble());break;
        case 3:System.out.print("Ключ: ");Node found=tree.find(sc.nextInt());if(found==null)System.out.println("Не знайдено");else{found.displayNode();System.out.println();}break;
        case 4:System.out.print("Ключ: ");System.out.println(tree.delete(sc.nextInt())?"Видалено":"Не знайдено");break;
        case 5:System.out.println("1 - прямий, 2 - симетричний, 3 - зворотний");int t=sc.nextInt();if(t>=1&&t<=3)tree.traverse(t);break;
        case 6:Node min=tree.minimum(),max=tree.maximum();if(min==null)System.out.println("Дерево порожнє");else System.out.println("Мін: "+min.iData+", макс: "+max.iData);break;
        case 7:tree.displayTree();break;default:System.out.println("Невідома команда");}
        }
    }
}
