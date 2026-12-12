package leetCodeQuestionsPackage;

import java.util.Stack;

/**
 * LeetCode Q1172 - Dinner Plate Stacks
 * ----------------------------------------
 *
 * Overview:
 *   Design stacks of fixed capacity with leftmost-available push, rightmost-nonempty pop and popAtStack(index). This file is an unfinished scaffold, not a working solution.
 *
 * Example:
 *   For capacity=2, push(1), push(2), popAtStack(0) should return 2. This example is a target contract, not an output verified by this scaffold.
 *
 * Approach:
 *   INCOMPLETE: push has no implementation; pop/popAtStack return placeholder 0; the current allocation is extremely large. Implementation and correctness review remain pending.
 *
 * Complexity:
 *   Not assessable until implemented; no valid time/space guarantees can be claimed for this scaffold.
 *
 */

public class Q1172_DinnerPlateStacks {

	public static void main(String[] args) {
		int capacity = 2;
		DinnerPlates obj = new DinnerPlates(0);

	}

}

class DinnerPlates {
	int[] db;
	int capacity;
	Stack<Integer> empty;
	int rightMostFull;

    public DinnerPlates(int capacity) {
        db = new int[Integer.MAX_VALUE];
        this.capacity = capacity;
        empty = new Stack<Integer>();
    }
    
    public void push(int val) {
    	
        
    }
    
    public int pop() {
        return 0;
    }
    
    public int popAtStack(int index) {
        return 0;
    }
}
