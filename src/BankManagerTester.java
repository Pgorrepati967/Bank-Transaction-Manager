/////////////////////////////// FILE HEADER //////////////////////////////////
//
// Title: BankManager tester class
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
 * Tester class for testing the functionality of the Transaction, TransactionHeap, and BankMangaer
 * classes
 */
public class BankManagerTester {

  /**
   * Tests the constructor for the Transaction class.
   * 
   * @return true if the test passes
   */
  public static boolean testTransactionConstructor() {
    Account person = new Account(1111, 500);
    try {
      Transaction withdrawalTest = new Transaction(person, 100, Transaction.Type.WITHDRAWAL);
      if (withdrawalTest.getPriority() != Transaction.Priority.NORMAL) {
        return false;
      }
      Transaction depositTest = new Transaction(person, 100, Transaction.Type.DEPOSIT);
      if (depositTest.getPriority() != Transaction.Priority.HIGH) {
        return false;
      }
      Transaction loanApplicationUrgentTest =
          new Transaction(person, 1000, Transaction.Type.LOAN_APPLICATION);
      if (loanApplicationUrgentTest.getPriority() != Transaction.Priority.URGENT) {
        return false;
      }
      Transaction loanApplicationLowTest =
          new Transaction(person, 2000, Transaction.Type.LOAN_APPLICATION);
      if (loanApplicationLowTest.getPriority() != Transaction.Priority.LOW) {
        return false;
      }
    } catch (Exception e) {
      return false;
    }
    try {
      Transaction invalidTransactionTest1 =
          new Transaction(person, -100, Transaction.Type.WITHDRAWAL);
      return false;
    } catch (IllegalArgumentException e) {
    }
    try {
      Transaction invalidTransactionTest2 = new Transaction(person, 0, Transaction.Type.WITHDRAWAL);
      return false;
    } catch (IllegalArgumentException e) {
    }

    return true;
  }

  /**
   * tests the Transaction.compareTo when the priorities are different
   * 
   * @return true if the test passes
   */
  public static boolean testTransactionCompareToPriority() {
    try {
      Account person = new Account(1111, 500);
      Transaction test1 = new Transaction(person, 100, Transaction.Type.DEPOSIT);
      Transaction test2 = new Transaction(person, 100, Transaction.Type.WITHDRAWAL);
      int result = test1.compareTo(test2);
      if (result <= 0) {
        return false;
      }
    } catch (Exception e) {
      return false;
    }
    return true;
  }

  /**
   * tests the Transaction.compareTo when the priorities are the same
   * 
   * @return true if the test passes
   */
  public static boolean testTransactionCompareToAccountBalance() {
    try {
      Account person1 = new Account(1111, 500);
      Account person2 = new Account(1111, 100);
      Transaction test1 = new Transaction(person1, 1000, Transaction.Type.DEPOSIT);
      Transaction test2 = new Transaction(person2, 50, Transaction.Type.DEPOSIT);
      int result = test1.compareTo(test2);
      if (result <= 0) {
        return false;
      }
    } catch (Exception e) {
      return false;
    }
    return true;
  }

  /**
   * Tests the TransactionHeap.addTransaction() method
   * 
   * @return true if the test passes
   */
  public static boolean testAddTransactionToHeap() {
    try {
      Account person = new Account(1111, 500);
      Transaction test = new Transaction(person, 200, Transaction.Type.WITHDRAWAL);
      TransactionHeap heap = new TransactionHeap(10);
      heap.addTransaction(test);
      Transaction result = heap.peek();
      if (!result.equals(test)) {
        return false;
      }
      if (heap.isEmpty()) {
        return false;
      }
      if (heap.getSize() != 1) {
        return false;
      }
    } catch (Exception e) {
      return false;
    }
    try {
      Account person = new Account(1111, 500);
      Transaction test = new Transaction(person, 200, Transaction.Type.WITHDRAWAL);
      TransactionHeap heap = new TransactionHeap(0);
      heap.addTransaction(test);
      return false;
    } catch (IllegalStateException e) {

    }
    return true;
  }

  /**
   * Tests the TransactionHeap.heapifyUp() and TransactionHeap.heapifyDown() methods
   * 
   * @return true if the test passes
   */
  public static boolean testHeapify() {
    try {
      TransactionHeap heap = new TransactionHeap(10);
      Account person = new Account(1111, 500);
      Transaction test1 = new Transaction(person, 100, Transaction.Type.WITHDRAWAL);
      Transaction test2 = new Transaction(person, 200, Transaction.Type.DEPOSIT);
      Transaction test3 = new Transaction(person, 150, Transaction.Type.WITHDRAWAL);
      heap.addTransaction(test1);
      heap.addTransaction(test2);
      heap.addTransaction(test3);
      if (heap.getSize() != 3) {
        return false;
      }
      if (heap.peek().getPriority() != Transaction.Priority.HIGH) {
        return false;
      }
      heap.getNextTransaction();
      if (heap.getSize() != 2) {
        return false;
      }
      if (heap.peek().getPriority() != Transaction.Priority.NORMAL) {
        return false;
      }
    } catch (Exception e) {
      return false;
    }
    return true;
  }

  /**
   * Tests the TransactionHeap.getNextTransaction() method
   * 
   * @return true if the test passes
   */
  public static boolean testGetNextTransactionFromHeap() {
    try {
      TransactionHeap heap = new TransactionHeap(10);
      Account person = new Account(1111, 500);
      Transaction test1 = new Transaction(person, 100, Transaction.Type.WITHDRAWAL);
      Transaction test2 = new Transaction(person, 200, Transaction.Type.DEPOSIT);
      Transaction test3 = new Transaction(person, 150, Transaction.Type.WITHDRAWAL);
      heap.addTransaction(test1);
      heap.addTransaction(test2);
      heap.addTransaction(test3);
      Transaction result = heap.getNextTransaction();
      if (heap.getSize() != 2) {
        return false;
      }
      if (!result.equals(test2)) {
        return false;
      }
    } catch (Exception e) {
      return false;
    }
    try {
      TransactionHeap heap = new TransactionHeap(10);
      heap.getNextTransaction();
      return false;
    } catch (NoSuchElementException e) {

    }
    return true;
  }

  /**
   * Tests the BankManager.queueTransaction() method
   * 
   * @return true if the test passes
   */
  public static boolean testQueueTransaction() {
    BankManager bankManager = new BankManager(10);
    Account person = new Account(1111, 500);
    Transaction test1 = new Transaction(person, 500, Transaction.Type.WITHDRAWAL);
    Transaction test2 = new Transaction(person, 1500, Transaction.Type.WITHDRAWAL);
    Transaction test3 = new Transaction(person, 1000000, Transaction.Type.WITHDRAWAL);
    bankManager.queueTransaction(test1);
    bankManager.queueTransaction(test2);
    bankManager.queueTransaction(test3);
    if (!bankManager.low.peek().equals(test1)) {
      return false;
    }
    if (!bankManager.medium.peek().equals(test2)) {
      return false;
    }
    if (!bankManager.high.peek().equals(test3)) {
      return false;
    }
    return true;
  }

  /**
   * Tests the BankManager.performTransaction() method
   * 
   * @return true if the test passes
   */
  public static boolean testPerformTransaction() {
    try {
      BankManager bankManager = new BankManager(10);
      Account person = new Account(1111, 500);
      Transaction test1 = new Transaction(person, 500, Transaction.Type.WITHDRAWAL);
      bankManager.queueTransaction(test1);
      if (!bankManager.low.peek().equals(test1)) {
        return false;
      }
      bankManager.performTransaction();
      if (!bankManager.low.isEmpty()) {
        return false;
      }
      if (person.getBalance() != 0) {
        return false;
      }
    } catch (Exception e) {
      return false;
    }
    try {
      BankManager bankManager = new BankManager(10);
      Account person = new Account(1111, 500);
      Transaction test1 = new Transaction(person, 500, Transaction.Type.DEPOSIT);
      bankManager.queueTransaction(test1);
      if (!bankManager.low.peek().equals(test1)) {
        return false;
      }
      bankManager.performTransaction();
      if (!bankManager.low.isEmpty()) {
        return false;
      }
      if (person.getBalance() != 1000) {
        return false;
      }
    } catch (Exception e) {
      return false;
    }
    try {
      BankManager bankManager = new BankManager(10);
      Account person = new Account(1111, 500);
      Transaction test1 = new Transaction(person, 2000, Transaction.Type.LOAN_APPLICATION);
      bankManager.queueTransaction(test1);
      if (!bankManager.medium.peek().equals(test1)) {
        return false;
      }
      bankManager.performTransaction();
      if (!bankManager.medium.isEmpty()) {
        return false;
      }
      if (person.getBalance() != 2500) {
        return false;
      }
    } catch (Exception e) {
      return false;
    }
    try {
      BankManager bankManager = new BankManager(10);
      Account person = new Account(1111, 500);
      Transaction test1 = new Transaction(person, 5000, Transaction.Type.LOAN_APPLICATION);
      bankManager.queueTransaction(test1);
      if (!bankManager.medium.peek().equals(test1)) {
        return false;
      }
      bankManager.performTransaction();
      if (!bankManager.medium.isEmpty()) {
        return false;
      }
      if (person.getBalance() != 500) {
        return false;
      }
    } catch (Exception e) {
      return false;
    }
    try {
      BankManager bankManager = new BankManager(10);
      Account person = new Account(1111, 500);
      Transaction test1 = new Transaction(person, 5000, Transaction.Type.WITHDRAWAL);
      bankManager.queueTransaction(test1);
      if (!bankManager.medium.peek().equals(test1)) {
        return false;
      }
      bankManager.performTransaction();
      return false;
    } catch (IllegalStateException e) {
    }
    try {
      BankManager bankManager = new BankManager(10);
      Account person = new Account(1111, 500);
      Transaction test1 = new Transaction(person, 5000, Transaction.Type.WITHDRAWAL);
      bankManager.performTransaction();
      return false;
    } catch (NoSuchElementException e) {
    }
    return true;
  }

  /**
   * Tests the BankManager.peekHighestPriorityTransaction() method
   * 
   * @return true if the test passes
   */
  public static boolean testPeekHighestPriorityTransaction() {
    try {
      BankManager bankManager = new BankManager(10);
      Account person = new Account(1111, 500);
      Transaction test1 = new Transaction(person, 100, Transaction.Type.WITHDRAWAL);
      Transaction test2 = new Transaction(person, 200, Transaction.Type.DEPOSIT);
      Transaction test3 = new Transaction(person, 150, Transaction.Type.WITHDRAWAL);
      bankManager.queueTransaction(test1);
      bankManager.queueTransaction(test2);
      bankManager.queueTransaction(test3);
      Transaction highestPriorityTransaction = bankManager.peekHighestPriorityTransaction();
      if (highestPriorityTransaction != test2) {
        return false;
      }
      if (!bankManager.low.peek().equals(test2)) {
        return false;
      }
    } catch (Exception e) {
      return false;
    }
    return true;
  }

  public static void main(String[] args) {
    System.out.println(
        "Transaction Constructor Tests: " + (testTransactionConstructor() ? "PASS" : "FAIL"));
    System.out.println(
        "CompareTo Tests for Priority: " + (testTransactionCompareToPriority() ? "PASS" : "FAIL"));
    System.out.println("CompareTo Tests for Account Balance: "
        + (testTransactionCompareToAccountBalance() ? "PASS" : "FAIL"));
    System.out.println(
        "Testing Add Transaction to Heap: " + (testAddTransactionToHeap() ? "PASS" : "FAIL"));
    System.out.println("Testing Heapify: " + (testHeapify() ? "PASS" : "FAIL"));
    System.out.println(
        "Testing Get Next Transaction: " + (testGetNextTransactionFromHeap() ? "PASS" : "FAIL"));
    System.out.println("Testing Queue Transaction: " + (testQueueTransaction() ? "PASS" : "FAIL"));
    System.out
        .println("Testing Perform Transaction: " + (testPerformTransaction() ? "PASS" : "FAIL"));
    System.out.println("Testing Peek Highest Priority Transaction: "
        + (testPeekHighestPriorityTransaction() ? "PASS" : "FAIL"));
  }
}
