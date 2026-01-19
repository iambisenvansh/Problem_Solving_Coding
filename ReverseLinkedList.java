public class ReverseLinkedList {

    static class ListNode{
        int val;
        ListNode next;

        ListNode(int val){
            this.val = val;
            this.next = null;
        }
    }

    public static ListNode reverseList(ListNode head){
        ListNode prev = null;
        ListNode curr = head;

        while(curr != null){
            ListNode next = curr.next;
            curr.next  = prev;
            prev = curr;
            curr = next;
        }
        return prev;
    }
    public static void main(String[] args) {
        ListNode head = new ListNode(1);
        head.next = new ListNode(3);
        head.next.next = new ListNode(5);
        head.next.next.next = new ListNode(6);


        ListNode reverseHead = reverseList(head);
        System.out.print("Reversed Linked List: ");
        while(reverseHead != null){
            System.out.print(reverseHead.val + " ");
            reverseHead = reverseHead.next;
        }
    }
    
}
