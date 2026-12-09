package Mastery;

/*
Program: QueueList.java
Last Date of this Revision: December 9, 2026
Purpose: Implements a queue using a linked list.
Author: Zubair Bechir
School: Crescent Heights
Course: Computer Programming 30
*/

/** A linked queue that stores objects. */
public class QueueList
{
   /** Creates an empty queue. */
   public QueueList()
   {
      front = null;
      rear = null;
      itemCount = 0;
   }

   /**
    * Adds an object to the rear of the queue.
    * @param data object to add
    */
   public void enqueue(Object data)
   {
      Node newNode = new Node(data);

      if (isEmpty())
      {
         front = newNode;
      }
      else
      {
         rear.next = newNode;
      }

      rear = newNode;
      itemCount++;
   }

   /**
    * Removes the front object.
    * @return removed object
    */
   public Object dequeue()
   {
      if (isEmpty())
      {
         return null;
      }

      Object data = front.data;
      front = front.next;
      itemCount--;

      if (isEmpty())
      {
         rear = null;
      }

      return data;
   }

   /**
    * Returns the front object without removing it.
    * @return front object
    */
   public Object front()
   {
      if (isEmpty())
      {
         return null;
      }

      return front.data;
   }

   /**
    * Checks whether the queue is empty.
    * @return true if empty
    */
   public boolean isEmpty()
   {
      return itemCount == 0;
   }

   /**
    * Returns the size of the queue.
    * @return number of objects
    */
   public int size()
   {
      return itemCount;
   }

   /** Removes all objects from the queue. */
   public void makeEmpty()
   {
      front = null;
      rear = null;
      itemCount = 0;
   }

   public static void main(String[] args)
   {
      QueueList queue = new QueueList();

      queue.enqueue("Apple");
      queue.enqueue("Banana");
      queue.enqueue("Orange");

      System.out.println("Front: " + queue.front());
      System.out.println("Removed: " + queue.dequeue());
      System.out.println("Front: " + queue.front());
      System.out.println("Size: " + queue.size());

      queue.makeEmpty();

      System.out.println("Empty: " + queue.isEmpty());
   }

   private Node front;
   private Node rear;
   private int itemCount;

   /** Stores an object and a reference to the next node. */
   private class Node
   {
      /**
       * Creates a node.
       * @param data object to store
       */
      private Node(Object data)
      {
         this.data = data;
         next = null;
      }

      private Object data;
      private Node next;
   }
}