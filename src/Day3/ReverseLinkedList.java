package Day3;



//iterative
public class ReverseLinkedList {
	public static ListNode reverseiterative(ListNode head) {
		ListNode prev=null;
		ListNode current=head;
		ListNode next=null;
		
		
		while (current!=null) {
			next=current.next;
			current.next=prev;
			prev=current;
			current=next;
			
		}
		return prev;
		
	}
	
	
	
	


	public static void main(String[] args) {
		ListNode head=new ListNode(1);
		head.next=new ListNode(2);
		head.next.next=new ListNode(3);
		ListNode reversed=reverseiterative(head);
		while(reversed!=null) {
			System.out.println(reversed.data + "");
			reversed=reversed.next;
			
		}
		
	}
}
			
		
		
		
	


	


