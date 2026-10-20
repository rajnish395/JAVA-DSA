package Queue;
import java.util.LinkedList;

public class queueLinkedList{
    LinkedList<Integer> list = new LinkedList<>();

    void enqueue (int data){
        list.add(data);
    }

    int dequeue() throws queueException{
        if(list.isEmpty()){
            throw new queueException();
        }
        return list.removeFirst();
    }

    int peek() throws queueException{
        if (list.isEmpty()){
            throw new queueException();
        }
        return list.getFirst();
    }

    void display(){
        System.out.print(list);
    }

    public static void main(String[] args){
        queueLinkedList q = new queueLinkedList();

        q.enqueue(10);
        q.enqueue(20);
        q.enqueue(30);

        System.out.println("queue :");
        q.display();

        try{
            System.out.println(q.peek());
            System.out.println(q.dequeue());
        }
        catch(Exception e){
            System.out.println(e.getMessage());
        }
        
    }
}