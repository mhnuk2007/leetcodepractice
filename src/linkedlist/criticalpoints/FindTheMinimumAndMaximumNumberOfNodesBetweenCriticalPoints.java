package linkedlist.criticalpoints;

// LeetCode 2058 · Find the Minimum and Maximum Number of Nodes Between Critical Points
/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
public class FindTheMinimumAndMaximumNumberOfNodesBetweenCriticalPoints {
    public int[] nodesBetweenCriticalPoints(ListNode head) {
        int firstIndex = -1, lastIndex = -1, prevIndex = -1;
        int minDistance = Integer.MAX_VALUE;

        ListNode prev = head;
        ListNode curr = head.next;
        int index = 1;

        while (curr.next != null) {
            if ((curr.val > prev.val && curr.val > curr.next.val) ||
                (curr.val < prev.val && curr.val < curr.next.val)) {
                // curr is a critical point
                if (firstIndex == -1) {
                    firstIndex = index;
                } else {
                    minDistance = Math.min(minDistance, index - prevIndex);
                }
                prevIndex = index;
                lastIndex = index;
            }
            prev = curr;
            curr = curr.next;
            index++;
        }

        if (firstIndex == -1 || firstIndex == lastIndex) {
            return new int[]{-1, -1};
        }

        int maxDistance = lastIndex - firstIndex;
        return new int[]{minDistance, maxDistance};
    }
}
