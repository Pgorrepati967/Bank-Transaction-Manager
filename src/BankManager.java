/////////////////////////////// FILE HEADER //////////////////////////////////
//
// Title: BankManager class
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
 * class for sorting and performing all transactions based on their priority/ how large the
 * transaction is
 */
public class BankManager {
  protected TransactionHeap low;
  protected TransactionHeap medium;
  protected TransactionHeap high;

  public BankManager(int capacity) {
    low = new TransactionHeap(capacity);
    medium = new TransactionHeap(capacity);
    high = new TransactionHeap(capacity);
  }

  /**
   * Gets and removes the next transaction from the priority queues. Take the transaction from the
   * highest available priority queue (high -> medium -> low).
   * 
   * @return The next transaction to process, null if there are no transactions.
   */
  public Transaction getNextTransaction() {
    if (!high.isEmpty()) {
      return high.getNextTransaction();
    } else if (!medium.isEmpty()) {

      return medium.getNextTransaction();
    } else if (!low.isEmpty()) {

      return low.getNextTransaction();
    } else {
      return null;
    }
  }

  /**
   * Gets the highest priority transaction from the priority queues without removing it. Take the
   * transaction from the highest available priority queue (high -> medium -> low).
   * 
   * @return the transaction with highest priority from all heaps and null if there are no
   *         transactions.
   */
  public Transaction peekHighestPriorityTransaction() {
    if (!high.isEmpty()) {
      return high.peek();
    } else if (!medium.isEmpty()) {

      return medium.peek();
    } else if (!low.isEmpty()) {

      return low.peek();
    } else {
      return null;
    }
  }

  /**
   * Adds a transaction to the BankManager according to the amount that the transaction is for low:
   * < 1000 medium: 1000 <= t < 1000000 high: >= 1000000
   * 
   * @param transaction the transaction to add to the BankManager
   */
  public void queueTransaction(Transaction transaction) {
    double amount = transaction.getAmount();
    if (amount < 1000) {
      low.addTransaction(transaction);
    } else if (amount < 1000000) {
      medium.addTransaction(transaction);
    } else {
      high.addTransaction(transaction);
    }
  }

  /**
   * Removes and processes the next transaction in the priority queue. Withdrawals should remove the
   * amount from the balance, deposits should add the amount to the balance, and loan applications
   * add the amount to the balance only if the loan amount is less than ten (10) times the account's
   * current balance.
   * 
   * @throws NoSuchElementException if there are no transactions to process
   * @throws IllegalStateException  if the account would overdraft
   */
  public void performTransaction() {
    Transaction transaction = this.getNextTransaction();
    if (transaction == null) {
      throw new NoSuchElementException();
    }
    String type = transaction.getType().name();
    if (type.equals("WITHDRAWAL")) {
      if (transaction.getAmount() > transaction.getUser().getBalance()) {
        throw new IllegalStateException();
      }
      transaction.getUser().withdraw(transaction.getAmount());
    } else if (type.equals("DEPOSIT")) {
      transaction.getUser().deposit(transaction.getAmount());
    } else if (type.equals("LOAN_APPLICATION")
        && transaction.getAmount() < 10 * transaction.getUser().getBalance()) {
      transaction.getUser().deposit(transaction.getAmount());
    }
  }

}

