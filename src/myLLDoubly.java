public class myLLDoubly <T>{
    private myLLNodeDoubly<T> head;

    public myLLDoubly(){
        head= null;
    }

    public void add(int index, T value) {
        if (head == null) {
                head = new myLLNodeDoubly<>(value);
        } else if (index == 0) {
                myLLNodeDoubly<T> newNode = new myLLNodeDoubly<T>(value);
                newNode.setNext(head);
                head = newNode;
        } else {
                myLLNodeDoubly<T> newNode = new myLLNodeDoubly<T>(value);
                newNode.setNext(getNode(index - 1).getNext());
                newNode.setPrev(getNode(index - 1));
                getNode(index - 1).setNext(newNode);
        }
    }
    public void set(int index, T value){
        if(index>=0&&getNode(index)!=null) {
            getNode(index).setValue(value);
        }
    }
    public myLLNodeDoubly<T> getNode(int index){
        myLLNodeDoubly<T> temp = head;
        int count=0;
        while(temp.getNext()!=null&&count<index) {
            temp = temp.getNext();
            count++;
        }
        if(count< index){
            return null;
        }
        return temp;
    }
    public T get(int index){
        if(index>=0&&getNode(index)!=null) {
            return getNode(index).getValue();
        }
        return null;
    }
    public int getIndex(T value){
        myLLNodeDoubly<T> temp = head;
        int count=0;
        while(temp.getNext()!=null||temp.getValue().equals(value)){
            if(temp.getValue().equals(value)){
                return count;
            }
            temp = temp.getNext();
            count++;
        }
        return -1;
    }
    public void remove(int index){
        if(index>=0&&getNode(index)!=null) {
            if (index != 0) {
                getNode(index + 1).setPrev(getNode(index - 1));
                getNode(index - 1).setNext(getNode(index + 1));
            } else {
                head = head.getNext();
            }
        }
    }
    public void remove(T value){
        if(head.getValue().equals(value)){
            head=head.getNext();
        }else {
            while (getIndex(value) != -1) {
                getNode(getIndex(value) + 1).setPrev(getNode(getIndex(value) - 1));
                getNode(getIndex(value) - 1).setNext(getNode(getIndex(value) + 1));
            }
        }
    }
}
