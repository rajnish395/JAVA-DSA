package Queue;
import java.util.ArrayList;

public class queueArrayList{
    ArrayList<Integer> list = new ArrayList<>();

    void enqueue(int data){
        list.add(data);
    }

    int dequeue() throws queueException{
        if (list.isEmpty()){
            throw new queueException();
        }
        return list.removeFirst();
    }

    int peek()throws queueException{
        if(list.isEmpty()){
            throw new queueException();
        }
        return list.getFirst();
    }

    void display(){
        System.out.print(list);
    }

    public static void main(String[] args){
        queueArrayList q = new queueArrayList();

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