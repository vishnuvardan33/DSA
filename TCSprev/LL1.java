public class LL1{
	public static class Node{
		int data;
		Node next;
		public Node(int data){
			this.data=data;
			this.next=null;
		}
	}
	public static Node head;
	public static Node tail;
	//methods
	public static void addFirst(int data){
		Node newNode=new Node(data);
		
		if(head == null){
			head=tail=newNode;
			return;
		}
		newNode.next=head;
		head=newNode;
	}
	public static void addLast(int data){
		Node newNode=new Node(data);
		if(head==null){
			head=tail=newNode;
			return;
		}
		tail.next=newNode;
		newNode=tail;
	}
	public static void print(){
		Node temp=head;
		while(temp!=null){
			System.out.print(temp.data+"->");
			temp=temp.next;
		}
		System.out.print("null");

	}
	public static void main(String args[]){
		LL1 ll=new LL1();
		ll.addFirst(2);
		ll.addFirst(1);
		ll.addLast(3);
		ll.addLast(4);
		ll.print();
	}
}
		
		

		

		
	