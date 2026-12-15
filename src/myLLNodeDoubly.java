public class myLLNodeDoubly <T>{
    private T value;
    private myLLNodeDoubly<T> next;
    private myLLNodeDoubly<T> prev;

    public myLLNodeDoubly(T v){
        this.value = v;
        this.next = null;
        this.prev = null;
    }

    public void setValue(T v){
        this.value =v;
    }

    public void setNext(myLLNodeDoubly<T> n){
        this.next = n;
    }

    public void setPrev(myLLNodeDoubly<T> n){
        this.prev = n;
    }

    public T getValue(){
        return this.value;
    }

    public myLLNodeDoubly<T> getNext(){
        return this.next;
    }

    public myLLNodeDoubly<T> getPrev(){
        return this.prev;
    }
}
