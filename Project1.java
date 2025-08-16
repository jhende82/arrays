import java.util.*;
import itsc2214.ArrayInt;

/**
 * This project creates a makeshift array class with our own methods to be used.
 * @author Cody Henderson
 * @version June 13, 2025
 */
public class Project1 implements ArrayInt{

    public int[] numbers;
    public int size;

    /**
     * Constructs a new Project1 with a length of capacity.
     * @param capacity Length of the array
     */
    public Project1(int capacity){
        this.size = 0;
        this.numbers = new int[capacity];
    }
    /**
     * Used to find the size of the array.
     * @return Size of the array
     */
    public int size(){
        return size;
    }

    /**
     * Finds the minimum of the array.
     * @return Minimum value in array, MIN_VALUE if the array is empty
     */
    public int getMinimum(){
        if(isEmpty()){
            return Integer.MIN_VALUE;
        }
        int min = numbers[0];
        for(int i = 0; i < size; i++){
            if(numbers[i]<min){
                min = numbers[i];
            }
        }
        return min;
    }

    /**
     * Finds the maximum of the array.
     * @return Maximum value in array, MAX_Value if array is empty
     */
    public int getMaximum(){
        if(isEmpty()){
            return Integer.MAX_VALUE;
        }
        int max = numbers[0];
        for(int i = 0; i < size; i++){
            if(numbers[i]>max){
                max = numbers[i];
            }
        }
        return max;
    }

    /**
     * Finds the average of all the numbers in the array.
     * @return Average of all numbers in array
     * @throws IllegalStateException If array is empty
     */
    public int getAverage(){
        if(isEmpty()){
            throw new IllegalStateException("Array is empty");
        }
        int sum = 0;
        for(int i = 0; i< size; i++){
            sum += numbers[i];
        }
        return sum/size;
    }

    /**
     * Used to see the range of an array of numbers.
     * @return Range from smallest to largest value in array
     */
    public int getRange(){
        int min = this.getMinimum();
        int max = this.getMaximum();
        return max - min;
    }

    /**
     * Finds how many values the array can hold.
     * @return Length of array
     */
    public int getCapacity(){
        return numbers.length;
    }

    /**
     * Checks to see if teh array is at capacity or not.
     * @return True or false depending on size
     */
    public boolean isFull(){
        return size() == getCapacity();
    }

    /**
     * Adds the specified value to the array as long as it is not full. 
     * @param value Value to be stored in array
     * @throws IllegalStateException If array is full
     */
    public void addValue(int value){
        if(isFull()){
            throw new IllegalStateException("Array is full");
        }
        numbers[size] = value;
        size++;
    }

    /**
     * Gets the value at the specified index.
     * @param index Specified index of value you want
     * @return Value at specified index
     * @throws IndexOutOfBoundsException If index is larger then array capacity
     */
    public int getValue(int index){
        if(index>this.getCapacity()){
            throw new IndexOutOfBoundsException("Index is larger then the array");
        }
        return numbers[index];
    }

    /**
     * Sets value at specifed index to value in arguments.
     * @param index Index of where you want to store the value
     * @param value Value you want stored at a specific index
     * @return Value that was inserted in the list
     * @throws IndexOutOfBoundsException if Index is larger then the array
     */
    public int setValue(int index, int value){
        if(index>this.getCapacity()){
            throw new IndexOutOfBoundsException("Index is larger then the array");
        }
        numbers[index] = value;
        return value;
    }

    /**
     * Randomly genrates n amount of new numbers in array.
     * @param n Number of numbers you want generated
     * @throws IllegalStateException If Array is full
     */
    public void addRandom(int n) {
        Random rand = new Random();
        if (size + n > getCapacity()){
            throw new IllegalStateException("Array is full");
        }
        for (int i = 0; i < n; i++) {
            numbers[size++] = rand.nextInt(100);
        }
    }

    /**
     * Removes the value at the specified index.
     * @param index Location of the value you want removed
     * @throws IndexOutOfBoundsException If index is less then 0 or larger then array size
     */
    public void removeValueAt(int index) {
        if (index < 0 || index >= size){
            throw new IndexOutOfBoundsException("Invalid index");
        }
        for (int i = index; i < size - 1; i++) {
            numbers[i] = numbers[i + 1];
        }
        size--;
    }

    /**
     * Checks to see if array is empty.
     * @return True if array is empty, false otherwise
     */
    public boolean isEmpty(){
        return this.size == 0;
    }

    /**
     * Checks to see if array has duplicates.
     * @return True is there are duplicates, false if there is not
     */
    public boolean hasDuplicates(){
        for(int i = 0; i<size; i++){
            for(int j = i+1; j<size; j++){
                if(numbers[i] == numbers[j]){
                    return true;
                }
            }
        }
        return false;
    }

}


    // TODO define the methods defined in ArrayInt
    // https://webpages.charlotte.edu/mperez19/itsc2214/javadoc/itsc2214/ArrayInt.html

