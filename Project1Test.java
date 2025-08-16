import org.junit.*;
import itsc2214.ArrayInt;

import static org.junit.Assert.*;

/**
 * TODO Write a one-sentence summary of your project here.
 * This project tests to see if Project1 functions properly.
 * @author Cody Henderson 
 * @version Jan 07, 2025
 */
public class Project1Test {

    private Project1 runner;

    /**
     * setup() method, runs before each of your test methods.
     * Use this method to recreate the objects needed for
     * testing your class.
     */
    @Before
    public void setup() {
        runner = new Project1(25);
    }

    /**
     * TODO: Describe what you are testing here.
     * Test 1 is going to create a new instance of the class.
     */
    @Test
    public void test1() {
        ArrayInt nums = new Project1(4);
        assertNotNull(nums);
        assertTrue(nums.isEmpty());
        assertFalse(nums.isFull());

        nums.addValue(100);
        assertFalse(nums.isEmpty());
        assertEquals(1, nums.size());
        nums.addValue(19);
        nums.addValue(19);
        nums.addValue(25);
        assertEquals(4, nums.size());
    }

    /**
     * Seeing if the proper exception is thrown.
     */
    @Test(expected = IndexOutOfBoundsException.class)
    public void testRemoveValueAtInvalidIndex() {
        runner.removeValueAt(30);
    }

    /**
     * Testing the setValue() method to make sure it sets the expected value correctly.
     */
    @Test
    public void testSetValue() {
        runner.addValue(1);
        runner.addValue(2);
        runner.setValue(0, 87);
        assertEquals(87, runner.getValue(0));
    }

    /**
     * Ensures isFull returns true when full, false otherwise.
     */
    @Test
    public void testIsFull() {
        assertFalse(runner.isFull());
        runner.addRandom(25);
        assertTrue(runner.isFull());
    }

    /**
     * Ensures isEmpty returns true only when structure is empty.
     */
    @Test
    public void testIsEmpty() {
        assertTrue(runner.isEmpty());
        runner.addValue(2);
        assertFalse(runner.isEmpty());
    }

    /**
     * Tests addRandom throws IllegalStateException when adding too many.
     * and works correctly otherwise.
     */
    @Test(expected = IllegalStateException.class)
    public void testAddRandomTooMany() {
        runner.addRandom(30);
    }

    /**
     * Test if addRandom works properly.
     */
    @Test
    public void testAddRandomValid() {
        runner.addRandom(10);
        assertEquals(10, runner.size());
    }

    /**
     * Tests removal of a valid index and checks behavior for invalid indices.
     */
    @Test
    public void testRemoveValue() {
        runner.addValue(1);
        runner.addValue(2);
        runner.addValue(30);
        runner.removeValueAt(1);
        assertEquals(2, runner.size());
        assertEquals(1, runner.getValue(0));
        assertEquals(30, runner.getValue(1));
    }

    /**
     * Confirms hasDuplicates works for duplicate and non-duplicate data.
     */
    @Test
    public void testHasDuplicates() {
        runner.addValue(5);
        runner.addValue(6);
        runner.addValue(7);
        assertFalse(runner.hasDuplicates());
        runner.addValue(7);
        assertTrue(runner.hasDuplicates());
    }

    /**
     * Tests getValue returns proper number for valid index.
     */
    @Test
    public void testGetValueValid() {
        runner.addValue(1);
        runner.addValue(2);
        assertEquals(2, runner.getValue(1));
    }

    /**
     * Test to make sure getvalue throws the proper exception.
     */
    @Test(expected = IndexOutOfBoundsException.class)
    public void testGetValueInvalid() {
        runner.getValue(30);
    }

    /**
     * Tests getMinimum and getMaximum edge cases and valid values.
     */
    @Test
    public void testGetMaxAndMin() {
        assertEquals(Integer.MIN_VALUE, runner.getMinimum());
        assertEquals(Integer.MAX_VALUE, runner.getMaximum());
        runner.addValue(10);
        runner.addValue(25);
        runner.addValue(37);
        assertEquals(10, runner.getMinimum());
        assertEquals(37, runner.getMaximum());
    }

    /**
     * Tests getAverage returns correct average and throws exception when empty.
     */
    @Test(expected = IllegalStateException.class)
    public void testGetAverageEmpty() {
        runner.getAverage();
    }

    /**
     * Test get average when it has valid numbers.
     */
    @Test
    public void testGetAverageValid() {
        runner.addValue(1);
        runner.addValue(2);
        runner.addValue(3);
        assertEquals(2.0, runner.getAverage(), 0.01);
    }

    /**
     * Tests getRange returns correct result using existing values.
     */
    @Test
    public void testGetRange() {
        runner.addValue(54);
        runner.addValue(4);
        runner.addValue(25);
        assertEquals(50, runner.getRange());
    }

    /**
     * Checks illegal state exception for addValue.
     */
    @Test(expected = IllegalStateException.class)
    public void testAddValueTooMany() {
        runner.addRandom(25);
        runner.addValue(2);
    }

    /**
     * Checks to see if proper excpetion is thrown when index is to large.
     */
    @Test(expected = IndexOutOfBoundsException.class)
    public void testSetValueInvalid(){
        runner.setValue(30, 25);
    }

    /**
     * Test to see if exception is thrown when index is <0.
     */
    @Test(expected = IndexOutOfBoundsException.class)
    public void testRemoveValueInvalid1(){
        runner.removeValueAt(-1);
    }
    
    /**
     * Test to see if exception is thrown when index is to large.
     */
    @Test(expected = IndexOutOfBoundsException.class)
    public void testRemoveValueInvalid2(){
        runner.removeValueAt(30);
    }
    
}
