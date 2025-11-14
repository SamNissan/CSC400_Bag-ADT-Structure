package Bag_Pacakge;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
* This class is a Bag class  based on console use to simulate the concept of Bag ADT. 
* This class demonstrate the concept of Java abstract where sthe methods are defined 
* without details or indication on how each operation implemented. 
* @author Sam G. Nissan
* @Revision -
* @Date: 11/14/2025
*/

public class Bag <T> {                  //Generic type List <T>
	private List <T> elements;         // private access modifier. It signifies that the elements field is only accessible within the class where it is declared//
	
	 /**
     * Creating a Constructor for empty Bag.
     */
    public Bag() {
        this.elements = new ArrayList<>();  //declaring Arraylist name elements 
    }

    /**
     * Creating an AddItme method that adds an item to the bag.
     * @param item The item to be added.
     */
    public void addItem(T item) {   
        elements.add(item);                                  // ArrayList.add(Object) add the first occurrence to the List
        System.out.println(item + " added to the bag.");
        System.out.println("");
    }//End of AddItem method 

    /**
     * Creating removeItme method that removes one occurrence of the item from the bag, if it exists.
     * @param item The item to be removed.
     */
    public void removeItem(T item) {
        elements.remove(item); // ArrayList.remove(Object) removes the first occurrence from the List
        System.out.println(item + " removed from the bag.");
        System.out.println("");
    }//End of the removeItem method 

    /**
     * This method checks if the item exists in the elements List.
     * It will return true if the item exists in the bag; otherwise, false.
     */
    public boolean containsItem(T item) {
        return elements.contains(item);
    } //End of contain method 

    /**
     * This method will look for items being repeated in the elements List
     * Counts the elements (frequency) of a specific item in the bag.
     * @param item The item to count.
     * @return The number of times the item appears in the bag.
     */
    public int countItem(T item) {
        int count = 0; //initial the frequent item to 0 
        
        //starting for-loop to iterate through frequency of items that being repetitive 
        for (T element : elements) {
            if (Objects.equals(element, item)) {
                count++;
            }
        }
        return count;
    }

    /**
     * This method to display all the all the elements in the elements List. 
     * Returns a string representation of the bag's contents.
     * @return A string display all elements in the bag.
     */
    @Override
    public String toString() {
        return "The elements in the Bag (List) are: " + elements.toString();
    }

} //End of Bag class
