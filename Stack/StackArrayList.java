package Stack;
import java.util.ArrayList;

public class StackArrayList{
    ArrayList<Integer> list = new ArrayList<>();

    void push(int data){
        list.add(data);
    }

    int pop() throws stackException{
        if (list.isEmpty()){
            throw new stackException();
        }
        return list.remove(list.size()-1);
    }

    int peek() throws stackException{
        if (list.isEmpty()){
            throw new stackException();

        }
        return list.get(list.size() - 1);
    }

    public static void main(String[] args){
        StackArrayList s = new StackArrayList();

        s.push(20);
        s.push(30);
        s.push(40);

        try{
           
            System.out.println(s.pop());
            System.out.print(s.peek());
            s.pop();
           
        }
        catch(stackException e){
           System.out.print(e.getMessage());
        }
     
    }
}