package com.ctrip.tour.tripservice.link;

import static com.ctrip.tour.tripservice.link.Common.*;

/**
 * @Author Andy Cao
 * @Date 2026/6/2 15:00
 * @Version 1.0
 * @Desc
 */
public class Link2Add {
    public static void main(String[] args) {
        ListNode node1 = new ListNode(2);
        ListNode node2 = new ListNode(4);
        ListNode node3 = new ListNode(3);
        node1.next = node2;
        node2.next = node3;

        ListNode node4 = new ListNode(5);
        ListNode node5 = new ListNode(6);
        ListNode node6 = new ListNode(4);
        node4.next = node5;
        node5.next = node6;

        ListNode node = addTwoNumbers(node1, node4);
        while (node != null) {
            System.out.printf(String.valueOf(node.val));
            node = node.next;
        }


    }

    public static ListNode addTwoNumbers (ListNode l1, ListNode l2){
        ListNode newLink=new ListNode(0);
        ListNode header=newLink;
        int step=0;
        while(l1!=null && l2!=null){
            ListNode current=new ListNode(0);
            int addValue=l1.val+l2.val+ step;
            step=addValue/10>=1?1:0;
            current.val=addValue%10;
            l1=l1.next;
            l2=l2.next;
            newLink.next=current;
            newLink=current;
        }
        while(l1!=null){
            ListNode current=new ListNode(0);
            int addValue=l1.val+ step;
            step=addValue/10>=1?1:0;
            current.val=addValue%10;
            l1=l1.next;
            newLink.next=current;
            newLink=current;
        }
        while(l2!=null){
            ListNode current=new ListNode(0);
            int addValue=l2.val+ step;
            step=addValue/10>=1?1:0;
            current.val=addValue%10;
            l2=l2.next;
            newLink.next=current;
            newLink=current;
        }
        if(step!=0){
            newLink.next=new ListNode(step);
        }
        return header.next;
    }
}
