/////////////////////////////// FILE HEADER //////////////////////////////////
//
// Title: TransactionHeap class
// Course: CS 300 Fall 2024
//
// Author: Praneeth Gorrepati
// Email: pgorrepati@wisc.edu
// Lecturer: Blerina Gkotse
//
//////////////////////// ASSISTANCE/HELP CITATIONS ////////////////////////////
//
// Persons: none
// Online Sources: docs.oracle.com,javapoint.com, and geeksforgeeks.org to check to find certain
/////////////////////////////// methods and understand
/////////////////////////////// what some methods did
//
//
///////////////////////////////////////////////////////////////////////////////
import java.util.NoSuchElementException;

/**
 * Class for implementing a heap/priority queue on Transactions
 */
public class TransactionHeap {
  private Transaction[] transactions;
  private int size;

  /**
   * Initializes transactions array with size capacity
   * 
   * @param capacity the length of the transactions heap array
   */
  public TransactionHeap(int capacity) {
    transactions = new Transaction[capacity];
    size = 0;
  }

  /**
   * This method adds a transaction to the heap if space allows.
   *
   * @param transaction the transaction to add to the heap
   * @throws IllegalStateException if the TransactionHeap is full.
   */
  public void addTransaction(Transaction transaction) {
    if (size >= transactions.length) {
      throw new IllegalStateException();
    }
    transactions[size] = transaction;
    heapifyUp(size);
    size++;
  }

  /**
   * Reinforces the heap rules after adding a Transaction to the end.
   *
   * @param index the index of the new Transaction
   */
  public void heapifyUp(int index) {
    while (index > 0) {
      int parentIndex = (index - 1) / 2;
      if (transactions[index].getPriority()
          .compareTo(transactions[parentIndex].getPriority()) > 0) {
        Transaction temp = transactions[index];
        transactions[index] = transactions[parentIndex];
        transactions[parentIndex] = temp;
        index = parentIndex;
      } else {
        break;
      }
    }
  }

  /**
   * Removes the next transaction from the priority queue.
   *
   * @return the next transaction in the priority queue
   * @throws NoSuchElementException if there are no transactions in the heap
   */
  public Transaction getNextTransaction() {
    if (size == 0) {
      throw new NoSuchElementException();
    }
    Transaction nextTransaction = transactions[0];
    transactions[0] = transactions[size - 1];
    transactions[size - 1] = null;
    size--;
    heapifyDown(0);
    return nextTransaction;
  }

  /**
   * Enforces the heap conditions after removing a Transaction from the heap
   * 
   * @param index the index whose subtree needs to be heapified
   */
  /**
   * Enforces the heap conditions after removing a Transaction from the heap.
   *
   * @param index the index whose subtree needs to be heapified
   */
  public void heapifyDown(int index) {
    while (index < size) {
      int leftChild = 2 * index + 1;
      int rightChild = 2 * index + 2;
      int largest = index;
      if (leftChild < size && transactions[leftChild].getPriority()
          .compareTo(transactions[largest].getPriority()) > 0) {
        largest = leftChild;
      }
      if (rightChild < size && transactions[rightChild].getPriority()
          .compareTo(transactions[largest].getPriority()) > 0) {
        largest = rightChild;
      }
      if (largest != index) {
        Transaction temp = transactions[index];
        transactions[index] = transactions[largest];
        transactions[largest] = temp;
        index = largest;
      } else {
        break;
      }
    }
  }

  /**
   * Returns the highest priority transaction without removing it from the heap.
   * 
   * @return the highest priority transaction without removing it from the heap.
   * @throws NoSuchElementException if there are no transactions in the heap
   */
  public Transaction peek() {
    if (size == 0) {
      throw new NoSuchElementException();
    }
    Transaction nextTransaction = transactions[0];
    return nextTransaction;
  }

  /**
   * Getter method for the heap size
   * 
   * @return the size
   */
  public int getSize() {
    return size;
  }

  /**
   * Tells if the heap has any elements in it
   * 
   * @return whether or not the heap is empty
   */
  public boolean isEmpty() {
    return size == 0;
  }

  /**
   * PROVIDED Creates and returns a deep copy of the heap's array of data.
   * 
   * @return the deep copy of the array holding the heap's data
   */
  public Transaction[] getHeapData() {
    Transaction[] list = new Transaction[this.transactions.length];
    for (int i = 0; i < list.length; i++)
      list[i] = this.transactions[i];
    return list;
  }

}
