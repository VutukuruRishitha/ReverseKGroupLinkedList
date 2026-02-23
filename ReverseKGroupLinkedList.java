// Definition for singly-linked list
class ListNode {
    int val;
    ListNode next;
    ListNode(int val) { this.val = val; }
}

public class ReverseKGroupLinkedList {

    // Method to reverse nodes in k-group
    public ListNode reverseKGroup(ListNode head, int k) {
        ListNode dummy = new ListNode(0);
        dummy.next = head;
        ListNode prevGroupEnd = dummy;

        while (true) {
            ListNode kth = prevGroupEnd;
            for (int i = 0; i < k; i++) {
                kth = kth.next;
                if (kth == null) {
                    return dummy.next; // fewer than k nodes remaining
                }
            }

            ListNode groupStart = prevGroupEnd.next;
            ListNode nextGroupStart = kth.next;

            // Reverse current group
            ListNode prev = nextGroupStart;
            ListNode curr = groupStart;
            while (curr != nextGroupStart) {
                ListNode temp = curr.next;
                curr.next = prev;
                prev = curr;
                curr = temp;
            }

            // Connect previous group to the reversed group
            prevGroupEnd.next = kth;
            prevGroupEnd = groupStart;
        }
    }

    // Helper method to build a linked list from an array
    public ListNode buildList(int[] arr) {
        if (arr.length == 0) return null;
        ListNode head = new ListNode(arr[0]);
        ListNode curr = head;
        for (int i = 1; i < arr.length; i++) {
            curr.next = new ListNode(arr[i]);
            curr = curr.next;
        }
        return head;
    }

    // Helper method to print a linked list
    public void printList(ListNode head) {
        ListNode curr = head;
        while (curr != null) {
            System.out.print(curr.val + " ");
            curr = curr.next;
        }
        System.out.println();
    }

    // Main method to test reverseKGroup
    public static void main(String[] args) {
        ReverseKGroupLinkedList solver = new ReverseKGroupLinkedList();

        int[] arr = {1, 2, 3, 4, 5, 6};
        int k = 3;
        ListNode head = solver.buildList(arr);

        System.out.print("Original List: ");
        solver.printList(head);

        ListNode reversed = solver.reverseKGroup(head, k);
        System.out.print("Reversed in k-group List: ");
        solver.printList(reversed);
    }
}