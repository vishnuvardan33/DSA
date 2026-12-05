public class MergeLL{
	public static class Node{
		int data;
		Node next;
		Node(int data){
			this.data=data;
			this.next=null;
		}
	}

	//merge two linked list
	public static Node merge(Node list1, Node list2){
		if(list1==null || list2==null){
			return list1==null ? list2:list1;
		}
		if(list1.data<=list2.data){
			list1.next=merge(list1.next,list2);
			return list1;
		}else{
			list2.next=merge(list1,list2.next);
			return list2;
		}
	}
	//print ll
	public static void print(Node head){
		Node temp=head;
		while(temp != null){
			System.out.print(temp.data+ " ");
			temp=temp.next;
		}
	}
	//main code
	public static void main(String[] args){
		Node list1=new Node(1);
		list1.next=new Node(2);
		list1.next.next=new Node(4);
		list1.next.next.next=new Node(6);
		System.out.println("first ll : ");
		print(list1);
		
		Node list2=new Node(3);
		list2.next=new Node(5);
		list2.next.next=new Node(7);
		System.out.println("second ll : ");
		print(list2);

		Node res=merge(list1,list2);
		System.out.println("merging two ll : ");
		print(res);
	}
}
		

		
	
	
		
		
	