package cs1632;

import java.util.LinkedList;

public class Stack<T> {
    protected LinkedList<T> stackdata;

    public Stack(){
        stackdata = new LinkedList<>();
    }

    public void push(T d){
        stackdata.addFirst(d);
    }

    public T pop(){
        T res = stackdata.getFirst();
        stackdata.remove();
        return res;
    }

    public T peek(){
        return stackdata.getFirst();
    }

    public Boolean isEmpty(){
        return stackdata.isEmpty();
    }

}
