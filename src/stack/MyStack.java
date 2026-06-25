package stack;

// last in first out
@SuppressWarnings("unchecked")
public class MyStack<T> {
    Object[]data;
    int top;
//    constructor
    MyStack(){
        data=new Object[16];
        top=-1;
    }

    public void push(T element){
        if(top==data.length-1){
            grow();
        }
//        first increment--> prefix
        data[++top]=element;
    }

    public boolean isEmpty(){
        return top==-1;
    }

    public T pop(){
        if(isEmpty()){
            return null;
        }
//        object to generic so warning aako thiyo
        T element=(T)data[top];
//        post fix
        data[top--]=null;
        return element;
    }

    public int size(){
        return top+1;
        // size and capacity are different
    }

    public T peek(){
        if (isEmpty()){
            return null;
        }
        return (T)data[top];
    }

    private void grow() {
        Object[]newData=new Object[data.length*2];
        System.arraycopy(data,0,newData,0,data.length);
        data=newData;
    }
}
