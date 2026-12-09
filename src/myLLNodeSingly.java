public class myLLNodeSingly <T> {
    private T value;
    private myLLNodeSingly<T> next;

    public myLLNodeSingly(T v){
        this.value = v;
    }

    public myLLNodeSingly(T v, myLLNodeSingly<T> n){
        this.value = v;
        this.next = n;
    }
}
