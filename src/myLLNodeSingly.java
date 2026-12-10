public class myLLNodeSingly <T> {
    private T value;
    private myLLNodeSingly<T> next;

    public myLLNodeSingly(T v){
        this.value = v;
        this.next = null;
    }

    public void setValue(T v){
        this.value =v;
    }

    public void setNext(myLLNodeSingly<T> n){
        this.next = n;
    }

    public T getValue(){
        return this.value;
    }

    public myLLNodeSingly<T> getNext(){
        return this.next;
    }
}
