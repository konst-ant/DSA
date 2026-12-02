package faang;


import java.util.NoSuchElementException;

public class MinStack {

	private static class Node {
		int value;
		int minSoFar;
		Node next;

		Node(int value, int minSoFar, Node next) {
			this.value = value;
			this.minSoFar = minSoFar;
			this.next = next;
		}
	}

	private Node head;

	public void push(int val) {
		int min = (head == null)
				? val
				: Math.min(val, head.minSoFar);

		head = new Node(val, min, head);
	}

	public int pop() {
		if (head == null) {
			throw new NoSuchElementException("Stack is empty");
		}

		int value = head.value;
		head = head.next;
		return value;
	}

	public int top() {
		if (head == null) {
			throw new NoSuchElementException("Stack is empty");
		}
		return head.value;
	}

	public int getMin() {
		if (head == null) {
			throw new NoSuchElementException("Stack is empty");
		}
		return head.minSoFar;
	}
}

