public class CycleLL {
	public static class Node{
		int data;
		Node next;
		public Node(int data){
			this.data=data;
			this.next=null;
		
		}
	}
	public static Node head;
	//inserting data into linked list
	public static void insert(int data){
		Node newNode= new Node(data);
		Node temp=head;
		if(temp == null){
			head=newNode;
			return;
		}
		while(temp.next != null){
			temp=temp.next;
		}
		temp.next=newNode;
	}
		
	//Detecting while loop existing in linked list
	public static boolean hasLoop(Node head){
		Node slow=head;
		Node fast=head;
		while(fast != null && fast.next != null){
			slow = slow.next;
			fast = fast.next.next;

			if(slow == fast){
				return true;
			}
		}
		return false;
	}
	//print the linked list
	public static void print(Node head){
		Node temp=head;
		while(temp != null){
			System.out.print(temp.data+"->");
			temp=temp.next;
		}
		System.out.print("null");
	}
	// main code runs heare...
	public static void main(String args[]){
		CycleLL ll = new CycleLL();
		ll.insert(1);
		ll.insert(2);
		ll.insert(3);
		ll.insert(2);
		ll.print(head);
		System.out.println(ll.hasLoop(head));
	}
}










	