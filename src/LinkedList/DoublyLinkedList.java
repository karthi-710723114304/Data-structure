package LinkedList;



class DublyNode{

	int data;

	DublyNode prev,next;

	public DublyNode(int data) {

		this.data=data;

		prev=next=null;

	}
}

class DubMethods{

	static DublyNode head,tail;

	public static void insertAtBeg(int data) {

		DublyNode node=new DublyNode(data);

		if(head == null && tail == null) {

			head=node;

			tail=node;

		}

		else {

			node.next=head;

			head.prev=node;

			head=node;

		}

	}

	public static void insertAtPos(int pos,int data) {

		DublyNode node=new DublyNode(data);

		if(pos==0) {

			insertAtBeg(data);

		}

		else {

			DublyNode temp=head;

			for(int i=1;i<pos;i++) {

				temp=temp.next;

			}

			node.next=temp.next;

			temp.next.prev=node;

			temp.next=node;

			node.prev=temp;

		}

	}


public static void display() {

	DublyNode temp=head;

	while(temp!=null) {

		System.out.println(temp.data+" ");

		temp=temp.next;

	}

}

}

public class DoublyLinkedList extends DubMethods {



public static void main(String[] args) {

	insertAtBeg(0);

	insertAtBeg(1);

	insertAtBeg(2);

	insertAtPos(1,5);

	display();

}

}