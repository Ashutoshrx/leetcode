package com.practice.leetcode.concepts;

import java.util.Stack;

class HelloWorld {

  public static void main(String[] args) throws Exception {
//    Node input= new Node(1,new Node(2,))
//    1->2->3->4->5 , k=2 ----- 2->1
    Node res=reverseRecursively(new Node(1, new Node(2, new Node(3, new Node(4, new Node(5))))),
            2,new Node(0),0);
    System.out.println(res);
  }

  private static Node reverseRecursively(Node input, int k, Node res, int currentIndex) {
    Stack<Integer> stack = new Stack<>();
    Node current = input;
    while (current.next != null && currentIndex < k) {
      stack.push(current.val);
      current = current.next;
      currentIndex++;
    }
//    1,2
    while (!stack.isEmpty()) {
      res.next = new Node(stack.pop());
    }
//    0.1.2
    if (currentIndex < k) {
      res = reverseRecursively(input, k, res, currentIndex);
    }
    return res.next;
  }
}

class Node {
  int val;
  Node next;

  public Node(int val, Node next) {
    this.val = val;
    this.next = next;
  }

  public Node(int val) {
    this.val = val;
  }
}



