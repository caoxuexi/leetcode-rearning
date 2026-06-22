package com.ctrip.tour.tripservice.link;

import com.ctrip.tour.tripservice.link.Common.*;
/**
 * @Author Andy Cao
 * @Date 2026/6/2 20:27
 * @Version 1.0
 * @Desc
 */
public class RemoveLinkList {
    public static void main(String[] args) {
        ListNode node1=new ListNode(1);
        ListNode node2=new ListNode(2);
        ListNode node3=new ListNode(3);
        ListNode node4=new ListNode(4);
        ListNode node5=new ListNode(5);
        node1.next=node2;
        node2.next=node3;
        node3.next=node4;
        node4.next=node5;
        removeNthFromEnd(node1,2);
        while(node1!=null){
            System.out.printf(String.valueOf(node1.val));
            node1=node1.next;
        }
    }
    public static ListNode removeNthFromEnd(ListNode head, int n) {
        ListNode dummy = new ListNode(0, head);
        ListNode first = head;
        ListNode second = dummy;
        for (int i = 0; i < n; ++i) {
            first = first.next;
        }
        while (first != null) {
            first = first.next;
            second = second.next;
        }
        second.next = second.next.next;
        ListNode ans = dummy.next;
        return ans;
    }
}
