
package datastructures;

import models.Order;

public class OrderQueue {

    // Node class for queue
    private class QueueNode {
        Order order;
        QueueNode next;

        QueueNode(Order order) {
            this.order = order;
            this.next = null;
        }
    }

    private QueueNode front;
    private QueueNode rear;
    private int size;

    public OrderQueue() {
        try {
            this.front = null;
            this.rear = null;
            this.size = 0;
        } catch (Exception e) {
            System.out.println("⚠️ Error initializing OrderQueue: " + e.getMessage());
        }
    }

    // Enqueue - Add order to queue
    public void enqueue(Order order) {

        try {

            if (order == null) {
                throw new IllegalArgumentException("Order cannot be null.");
            }

            QueueNode newNode = new QueueNode(order);

            if (isEmpty()) {
                front = rear = newNode;
            } else {
                rear.next = newNode;
                rear = newNode;
            }

            size++;

            System.out.println("✅ Order added to processing queue: Order #" + order.getOrderId());

        } catch (IllegalArgumentException e) {
            System.out.println("⚠️ Error: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("⚠️ Unexpected error while adding order to queue.");
        }
    }

    // Dequeue - Process order
    public Order dequeue() {

        try {

            if (isEmpty()) {
                System.out.println("❌ No orders to process!");
                return null;
            }

            Order order = front.order;
            front = front.next;

            if (front == null) {
                rear = null;
            }

            size--;

            if (order != null) {
                System.out.println("✅ Processing order: Order #" + order.getOrderId());
            } else {
                System.out.println("⚠️ Processing unknown order.");
            }

            return order;

        } catch (Exception e) {
            System.out.println("⚠️ Unexpected error while processing order.");
            return null;
        }
    }

    // Peek front order
    public Order peek() {

        try {

            if (isEmpty()) {
                return null;
            }

            return front.order;

        } catch (Exception e) {
            System.out.println("⚠️ Unexpected error while peeking queue.");
            return null;
        }
    }

    // Display all pending orders
    public void displayQueue() {

        try {

            System.out.println("\n📋 ORDER PROCESSING QUEUE:");
            System.out.println("═".repeat(80));

            if (isEmpty()) {
                System.out.println("No pending orders!");
            } else {

                QueueNode current = front;
                int position = 1;

                while (current != null) {

                    if (current.order != null) {
                        System.out.println("Position " + position + ": " + current.order);
                    } else {
                        System.out.println("Position " + position + ": (Unknown Order)");
                    }

                    current = current.next;
                    position++;
                }
            }

            System.out.println("═".repeat(80));

        } catch (Exception e) {
            System.out.println("⚠️ Error displaying order queue.");
        }
    }

    // Check if queue is empty
    public boolean isEmpty() {

        try {
            return front == null;
        } catch (Exception e) {
            System.out.println("⚠️ Error checking queue status.");
            return true;
        }
    }

    // Get queue size
    public int getSize() {

        try {
            return size;
        } catch (Exception e) {
            System.out.println("⚠️ Error retrieving queue size.");
            return 0;
        }
    }
}

