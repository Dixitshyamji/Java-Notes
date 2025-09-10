public class Linkedlist_practice {
    public static class Node{ // initilizing Node class
        int data;
        Node next;
        public Node(int val){ // Constructer
            this.data = val;
            this.next = null;
        }  
    }
     
    //1.reverse a LL
   public static Node reverse(Node h){
    Node curr = h;
    Node prev = null;
    Node next;

    while( curr!= null){
        next = curr.next;
        curr.next = prev;
        prev = curr;
        curr = next;
    }
    return prev;
   }
   //2. check cycle in LL
   public static boolean checkCycle(Node h){
    
   Node slow = h;
   Node fast = h;
   while(fast != null && fast.next != null){
    slow = slow.next;
    fast = fast.next.next;
    if(slow == fast){
        return true;
        }
    }
    return false;
   }
   //3. Remove first element
   public static int remove(Node h){
    if(h == null) return Integer.MIN_VALUE;
    int val = h.data;
    h.data = h.next.data;
    h = h.next;
    return val;
   }
   //4. Remove last element
   public static Node removelast(Node h){
    if(h == null || h.next == null){
        return null;
    }
    int s = size(h);
    Node curr = h;
    for(int i=0; i<s-2; i++){ 
        curr = curr.next;
    }
    curr.next = null;
    return h;


   }
   // 5. Add at First element
   public static Node addF(Node h, int val){
    Node n = new Node(val);
    n.next = h;
    h = n;
    return h;
   }
   // 6. Remove Nth Node from LL
   public static Node deletNth(Node h, int idx){
    
    Node curr = h;
    for(int i=0; i<idx-1; i++){
        curr = curr.next;
    }
    if(curr.next != null){
        curr.next = curr.next.next;
    }
    
    return h;
   }
   // 7. insert value at idx 
   public static Node insert(int val, Node h, int idx ){
    Node tmp = h;
    Node nw = new Node(val);
    int i=0;
    while(tmp.next != null && i<idx-1){
        tmp = tmp.next;
        i++;
    }
    if (tmp != null) {
        nw.next = tmp.next;
        tmp.next = nw;
    } 
    return h;
   }
   // 8. Add a LL in the end of a LL
   public static Node addLLast(Node h1, Node h2){
    if(h1 == null) return h2;
    if(h2 == null){
        return h1;
    }
    Node tmp = h1;
    while(tmp.next != null){
        tmp = tmp.next;
    }
    tmp.next = h2;
    return h1;

   }
   // 9. Merge Two Sorted LL
   public static Node mergeSort(Node h1, Node h2){
    if(h1 == null){
        return h2;
    }
    if(h2 == null){
        return h1;
    }
    Node tmp1 = h1;
    Node tmp2 = h2;
    Node dummy = new Node(-1);
    Node tail = dummy;
    while(tmp1 != null && tmp2 != null){
        if(tmp1.data < tmp2.data){
            tail.next = tmp1;
            tmp1 = tmp1.next;
        }else{
            tail.next = tmp2;
            tmp2 = tmp2.next;
        }
        tail = tail.next;
        
    }
    if (tmp1 != null) {
        tail.next = tmp1;
    } else {
        tail.next = tmp2;
    }
    return dummy.next;
   }
    // Helper function to print LL
    public static void printLL(Node h){
        while( h != null){
            System.out.print(h.data+"->");
            h=h.next;
        }
        System.out.println("null");
    }

    // Helper function for size
    public static int size(Node h){
        int s =0;
        while(h!= null){
            s++;
            h=h.next;
        }
        return s;
    }
    public static void main(String[] args) {
        // Node head = new Node(5);
        Node head = new Node(1);
        head.next = new Node(2);
        head.next.next = new Node(3);
        head.next.next.next = new Node(4);
        Node head2 = new Node(5);
        head2.next = new Node(6);
        head2.next.next = new Node(7);
        // creating cycle in LL
        // head.next.next.next.next = head.next;
        
        // printLL(head);
        // head = reverse(head);
        // printLL(head);
        // System.out.println(checkCycle(head));
        // printLL(head);
        // head = removelast(head);
        // printLL(head);
        // head = addF(head, 10);
        // printLL(head);
        // head = deletNth(head, 2);
        // printLL(head);
        // insert(100, head, 2);
        // printLL(head);
        // head = addLLast(head, head2);
        // printLL(head);
        Node res = new Node(-1);
        res.next = mergeSort(head, head2);
        printLL(res.next);

    }
}