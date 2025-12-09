public class SingelLinkedList {
    Node head;
    SingelLinkedList(){
        this.head = null;
    }
    public void addAtFront(int data){
         Node newNode = new Node(data,this.head);

         this.head = newNode;
    }
    public void addAtBack(int data){
        Node newNode = new Node(data, null);
        Node nodeTemp = this.head;
        if(this.head == null){
            this.head = newNode;
            return;
        }
        while(nodeTemp.next != null){
            nodeTemp = nodeTemp.next;
        }
        nodeTemp.next = newNode;
    }
    public void removeFromLast(){
        if(head == null){
            return;
        }
        if(head.next == null){
            head = null;
            return;
        }
        Node nodeLast = head;
        while(nodeLast.next.next != null){
            nodeLast = nodeLast.next;
        }
        nodeLast.next = null;
    }
    @Override
    public String toString(){

    }
}
