package com.ctrip.tour.tripservice.link;

import com.ctrip.tour.tripservice.link.Common.*;

/**
 * @Author Andy Cao
 * @Date 2026/6/2 20:38
 * @Version 1.0
 * @Desc
 */
public class SwapLink {
    public static void main(String[] args) {
        ListNode node1 = new ListNode(1);
        ListNode node2 = new ListNode(2);
        ListNode node3 = new ListNode(3);
        ListNode node4 = new ListNode(4);
        ListNode node5 = new ListNode(5);
        ListNode node6 = new ListNode(6);
        node1.next = node2;
        node2.next = node3;
        node3.next = node4;
        node4.next = node5;
        node5.next = node6;

        ListNode listNode = swapPairs(node1);
        while (listNode != null) {
            System.out.println(String.valueOf(listNode.val));
            listNode = listNode.next;
        }
    }


    public static ListNode swapPairs(ListNode head) {
        ListNode dummyHead = new ListNode(0);
        dummyHead.next = head;
        ListNode pre = dummyHead;
        while (pre.next != null && pre.next.next != null) {
            ListNode node1 = pre.next;
            ListNode node2 = pre.next.next;
            pre.next = node2;
            node1.next = node2.next;
            node2.next = node1;
            pre = node1;
        }
        return dummyHead.next;
    }

    public static ListNode reverseKGroup(ListNode head, int k) {
        ListNode current=head;
        //终止条件
        for (int i = 0; i < k; i++) {
            if(current==null){
                return head;
            }
            current=current.next;
        }

        // 递归主逻辑, 每k个为一组进行递归, 返回的是其余已经反转好的节点的头节点
        ListNode firstOtherNode = reverseKGroup(current, k);
        ListNode pre=firstOtherNode;
        for (int i = 0; i < k; i++){
            ListNode next = head.next;
            head.next=pre;
            pre=head;
            head=next;
        }
        return pre;
    }
}
