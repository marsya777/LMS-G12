package lms.borrowing;

import java.util.ArrayList;
import java.util.List;
import lms.model.BorrowRequest;

/**
 * OWNER: Member 2.
 * FIFO queue of BorrowRequest. TODO: implement with your own linked nodes
 * (head = front, tail = rear) or a circular array. Do NOT use java.util.Queue.
 */
public class BorrowQueue {

    private class Node{
        BorrowRequest data;
        Node next;

        Node(BorrowRequest data){
            this.data=data;
            this.next=null;
        }
    }

    //FRONT NAD REAR pointers
    private Node head=null;
    private Node tail=null;

    //add request at rear
    public void enqueue(BorrowRequest request) {
        
        if(request == null){
            return;
        }

        Node newNode = new Node(request);

        if(isEmpty()){
            head=newNode;
            tail=newNode;
        } else{
            tail.next=newNode;
            tail=newNode;
        }
    }

    //remove request from front
    public BorrowRequest dequeue() {
       
       if(isEmpty()){
        return null;
       }

       BorrowRequest request=head.data;
       head=head.next;

       //reset tail if queue becoes empty
       if(head==null){
        tail=null;
       }

       return request;
    }

    //view first request without removing it
    public BorrowRequest peek() {
        
        if(isEmpty()){
            return null;
        }
        return head.data;
    }

    //check whether queue is empty
    public boolean isEmpty() {
        return head==null;
    }

    //return all requests from front to rear
    public List<BorrowRequest> toList() {
        List<BorrowRequest> requests=new ArrayList<>();

        Node current=head;

        while(current!=null){
            requests.add(current.data);
            current=current.next;
        }

        return requests;
    }
}

