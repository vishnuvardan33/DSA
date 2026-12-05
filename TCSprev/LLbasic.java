import java.util.*;
public class LLbasic{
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
	public void addFirst(int data){
		Node newNode=new Node(data);//create a new node
		if(head == null){//head is empty
			head=tail=newNode;
			return;
		}
		newNode.next=head;//link
		head=newNode;
	}
	public void addLast(int data){
		Node newNode=new Node(data);
		if(head==null){
			head=tail=newNode;
			return;
		}
		tail.next=newNode;
		tail=newNode;
	}
	public void printlist(){
		Node temp=head;
		while(temp!=null){
			System.out.print(temp.data+"->");
			temp=temp.next;
		}
		System.out.println("NULL");
	}
	public static void main(String args[]){
		LLbasic ll = new LLbasic();
		ll.addFirst(1);
		ll.addFirst(0);
		ll.addLast(2);
		ll.addLast(3);
		ll.printlist();
	}
}