package com.ctrip.tour.tripservice.link;

import static com.ctrip.tour.tripservice.link.Common.*;
/**
 * @Author Andy Cao
 * @Date 2026/6/2 13:57
 * @Version 1.0
 * @Desc
 */
public class RingLink {
    public static void main(String[] args) {
        ListNode node1=new ListNode(1);
        ListNode node2=new ListNode(3);
        ListNode node3=new ListNode(5);
        node1.next=node2;
        node2.next=node3;

        ListNode node4=new ListNode(1);
        ListNode node5=new ListNode(2);
        ListNode node6=new ListNode(4);
        node4.next=node5;
        node5.next=node6;

        ListNode node = mergeTwoLists(node1, node4);
        while(node!=null){
            System.out.printf(String.valueOf(node.val));
            node=node.next;
        }
    }

    public static ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        ListNode current=new ListNode(0);
        ListNode head=current;
        while(list1!=null && list2!=null){
            if(list1.val<=list2.val){
                current.next=list1;
                list1=list1.next;
            }else{
                current.next=list2;;
                list2=list2.next;
            }
            current=current.next;
        }
        if(list1!=null){
            current.next=list1;
        }
        if(list2!=null){
            current.next=list2;
        }
        return head.next;
    }

    public static ListNode hasCycle(ListNode head) {
        if(head==null){
            return null;
        }
        ListNode slow = head, fast = head;
        boolean hasRing=false;
        while (fast!=null && fast.next!=null) {
            slow = slow.next;
            fast = fast.next.next;
            if (slow == fast) {
                hasRing=true;
                break;
            }
        }
        if(!hasRing){
            return null;
        }
        ListNode ptr=head;

        while (ptr!=slow) {
            ptr=ptr.next;
            slow=slow.next;
        }
        return ptr;
    }




}
