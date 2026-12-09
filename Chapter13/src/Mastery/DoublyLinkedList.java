package Mastery;

/*
Program: DoublyLinkedList.java
Last Date of this Revision: December 9, 2026
Purpose: Creates and manages a doubly linked list.
Author: Zubair Bechir
School: Crescent Heights
Course: Computer Programming 30
*/

/** Represents a doubly linked list. */
public class DoublyLinkedList
{
   /** Creates an empty list. */
   public DoublyLinkedList()
   {
      head = null;
      tail = null;
   }

   /**
    * Adds an item to the front of the list.
    * @param data item to add
    */
   public void addAtFront(String data)
   {
      Node newNode = new Node(data);

      if (head == null)
      {
         tail = newNode;
      }
      else
      {
         head.prev = newNode;
         newNode.next = head;
      }

      head = newNode;
   }

   /**
    * Adds an item to the end of the list.
    * @param data item to add
    */
   public void addAtEnd(String data)
   {
      Node newNode = new Node(data);

      if (tail == null)
      {
         head = newNode;
      }
      else
      {
         tail.next = newNode;
         newNode.prev = tail;
      }

      tail = newNode;
   }

   /**
    * Removes an item from the list.
    * @param data item to remove
    */
   public void remove(String data)
   {
      Node current = head;

      while (current != null && !current.data.equals(data))
      {
         current = current.next;
      }

      if (current != null)
      {
         if (current.prev == null)
         {
            head = current.next;
         }
         else
         {
            current.prev.next = current.next;
         }

         if (current.next == null)
         {
            tail = current.prev;
         }
         else
         {
            current.next.prev = current.prev;
         }
      }
   }

   /** Displays the list in forward order. */
   public void displayList()
   {
      Node current = head;

      while (current != null)
      {
         System.out.println(current.data);
         current = current.next;
      }
   }

   /** Displays the list in reverse order. */
   public void displayReverseList()
   {
      Node current = tail;

      while (current != null)
      {
         System.out.println(current.data);
         current = current.prev;
      }
   }

   public static void main(String[] args)
   {
      DoublyLinkedList list = new DoublyLinkedList();

      list.addAtFront("Jeni");
      list.addAtFront("Raj");
      list.addAtEnd("Yuri");

      System.out.println("Forward List:");
      list.displayList();

      System.out.println("Reverse List:");
      list.displayReverseList();

      list.remove("Jeni");

      System.out.println("After Removal:");
      list.displayList();
   }

   private Node head;
   private Node tail;

   /** Represents a node in the list. */
   private class Node
   {
      /**
       * Creates a new node.
       * @param data item to store
       */
      private Node(String data)
      {
         this.data = data;
         next = null;
         prev = null;
      }

      private String data;
      private Node next;
      private Node prev;
   }
}