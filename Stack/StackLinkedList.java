package Stack;
import java.util.LinkedList;

public class StackLinkedList{
    LinkedList<Integer> list = new LinkedList<>();

    void push(int data){
        list.add(data);
    }

    int pop() throws stackException{
        if (list.isEmpty()){
            throw new stackException();
        }
        return list.remove(list.size() - 1);
    }

    int peek() throws stackException{
        if (list.isEmpty()){
            throw new stackException();
        }
        return list.get(list.size() - 1);
    }

    public static void main(String[] args){
        StackLinkedList s = new StackLinkedList();

        s.push(10);
        s.push(20);
        s.push(30);

        try{
            System.out.println(s.peek());
            System.out.println(s.pop());
            
        }
        catch(stackException e){
            System.out.println(e.getMessage());
        }
    }
}