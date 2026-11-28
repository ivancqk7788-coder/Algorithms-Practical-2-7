package asd;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println("Практичні роботи №2–7. Алгоритми та структури даних");
        System.out.println(" 1 - Практична 2: ArrayProject");
        System.out.println(" 2 - Практична 2: LowArray");
        System.out.println(" 3 - Практична 2: LowArrayMenu");
        System.out.println(" 4 - Практична 3: BubbleSort");
        System.out.println(" 5 - Практична 3: InsertSort");
        System.out.println(" 6 - Практична 3: SelectSort");
        System.out.println(" 7 - Практична 4: EvenOdd");
        System.out.println(" 8 - Практична 4: LetterNumber");
        System.out.println(" 9 - Практична 4: Reverse");
        System.out.println("10 - Практична 4: Stack");
        System.out.println("11 - Практична 4: VowelConsonant");
        System.out.println("12 - Практична 5: Deque");
        System.out.println("13 - Практична 5: PriorityQ");
        System.out.println("14 - Практична 5: Queue");
        System.out.println("15 - Практична 5: QueueNoCounter");
        System.out.println("16 - Практична 5: ThirdLetter");
        System.out.println("17 - Практична 6: FirstLastList");
        System.out.println("18 - Практична 6: LinkQueue");
        System.out.println("19 - Практична 6: LinkStack");
        System.out.println("20 - Практична 6: LinkedLists");
        System.out.println("21 - Практична 7: BinaryTree");
        System.out.println("0 - вихід");
        System.out.print("Виберіть завдання: ");
        StringBuilder input = new StringBuilder();
        int ch;
        while ((ch = System.in.read()) != -1 && ch != '\n') {
            if (ch != '\r') input.append((char) ch);
        }
        int choice;
        try { choice = Integer.parseInt(input.toString().trim()); }
        catch (NumberFormatException e) { System.out.println("Невірний номер"); return; }
        switch (choice) {
            case 0: break;
            case 1: lr02.arrayproject.Array.main(new String[0]); break;
            case 2: lr02.lowarray.LowArrayApp.main(new String[0]); break;
            case 3: lr02.lowarraymenu.LowArrayApp.main(new String[0]); break;
            case 4: lr03.bubblesort.BubbleSortApp.main(new String[0]); break;
            case 5: lr03.insertsort.InsertSortApp.main(new String[0]); break;
            case 6: lr03.selectsort.SelectSortApp.main(new String[0]); break;
            case 7: lr04.evenodd.EvenOdd.main(new String[0]); break;
            case 8: lr04.letternumber.LetterNumber.main(new String[0]); break;
            case 9: lr04.reverse.ReverseApp.main(new String[0]); break;
            case 10: lr04.stack.StackApp.main(new String[0]); break;
            case 11: lr04.vowelconsonant.VowelConsonant.main(new String[0]); break;
            case 12: lr05.deque.DequeApp.main(new String[0]); break;
            case 13: lr05.priorityq.PriorityQApp.main(new String[0]); break;
            case 14: lr05.queue.QueueApp.main(new String[0]); break;
            case 15: lr05.queuenocounter.QueueApp.main(new String[0]); break;
            case 16: lr05.thirdletter.ThirdLetter.main(new String[0]); break;
            case 17: lr06.firstlastlist.FirstLastApp.main(new String[0]); break;
            case 18: lr06.linkqueue.LinkQueueApp.main(new String[0]); break;
            case 19: lr06.linkstack.LinkStackApp.main(new String[0]); break;
            case 20: lr06.linkedlists.LinkListApp.main(new String[0]); break;
            case 21: lr07.binarytree.TreeApp.main(new String[0]); break;
            default: System.out.println("Невірний номер");
        }
    }
}
