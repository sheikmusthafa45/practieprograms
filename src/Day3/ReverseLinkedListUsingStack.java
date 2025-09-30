package Day3;

import java.util.Stack;

public class ReverseLinkedListUsingStack {
	public static ListNode reverseUsingStack(ListNode head) {
		
		if(head==null) return null;
			Stack<ListNode> stack =new Stack<>();
			ListNode current=head;
			//push all nodes to stack
			
			while(current!=null) {
				stack.push(current);
				current=current.next;
				
			}
			//pop and reconnect
			ListNode newHead=stack.pop();
			current=newHead;
			
			while(!stack.isEmpty()) {
				current.next=stack.pop();
				current=current.next;
				
				}
			current.next=null;
			return newHead;
	}
	public static void main(String[] args) {
		ListNode head=new ListNode(1);
		head.next=new ListNode(2);
		head.next.next=new ListNode(3);
		ListNode reversed=reverseUsingStack(head);
		while(reversed!=null) {
			System.out.println(reversed.data + "");
			reversed=reversed.next;
	}
			
	}
}

