package leetCodeQuestionsPackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Stack;

/**
 *
 * LeetCode Q155 - Min Stack
 *
 * 📘 Problem Statement:
 *
 * Design a stack that supports the following operations in O(1) time:
 *
 * 1. push(x) 2. pop() 3. top() 4. getMin()
 *
 * getMin() should always return the minimum element currently present in the
 * stack.
 *
 * 🧩 Example:
 *
 * Operations:
 *
 * ["MinStack","push","push","push","getMin","pop","top","getMin"]
 *
 * Arguments:
 *
 * [[],[-2],[0],[-3],[],[],[],[]]
 *
 * Output:
 *
 * [null,null,null,null,-3,null,0,-2]
 *
 * ⚙️ Approach:
 *
 * Maintain two stacks:
 *
 * 1. elementStack Stores all elements.
 *
 * 2. minStack Stores only minimum candidates.
 *
 * Whenever a value is pushed:
 *
 * - Push it into elementStack. - Push it into minStack if: a) minStack is empty
 * b) value <= current minimum
 *
 * Whenever a value is popped:
 *
 * - Remove from elementStack. - If the removed value equals the current
 * minimum, remove it from minStack as well.
 *
 * This guarantees O(1) minimum lookup.
 *
 * 🧩 Example:
 *
 * Push 100
 *
 * elementStack = [100] minStack = [100]
 *
 * Push 2
 *
 * elementStack = [100, 2] minStack = [100, 2]
 *
 * Push 50
 *
 * elementStack = [100, 2, 50] minStack = [100, 2]
 *
 * Push 2
 *
 * elementStack = [100, 2, 50, 2] minStack = [100, 2, 2]
 *
 * Notice duplicate minimum values are stored.
 *
 * This ensures correctness when one occurrence is removed.
 *
 * 🧮 Complexity Analysis:
 *
 * Push : O(1) Pop : O(1) Top : O(1) GetMin : O(1)
 *
 * Space : O(N)
 *
 * 🧠 Key Insights:
 *
 * - Auxiliary stack technique. - Duplicate minimum values must be stored. -
 * Similar to StackWithGetMinimum implementation. - Classic Stack Design
 * problem.
 *
 * 🔍 Related Topics:
 *
 * Stack, Design, Auxiliary Stack, O(1) Data Structures
 *
 * Author: Nishant Anand Repository: DSA Learning
 
 * Overview:
 *   Implement push, pop, top and getMin with constant-time access to the current minimum.
 *
 * Complexity:
 *   O(1) per operation, O(n) total stored stack elements.
 *
 */
public class Q155_MinStack {

	/**
	 * Local test harness that simulates LeetCode input format.
	 *
	 * Operations and arguments can be copied directly from LeetCode examples to
	 * validate the implementation locally.
	 *
	 * @param args Command-line arguments
	 */
	public static void main(String[] args) {

		/*
		 * Example 1:
		 *
		 * Expected Output: [null,null,null,null,-3,null,0,-2]
		 */

//		String[] operations = {
//				"MinStack",
//				"push",
//				"push",
//				"push",
//				"getMin",
//				"pop",
//				"top",
//				"getMin"
//		};
//
//		Integer[][] arguments = {
//				{},
//				{-2},
//				{0},
//				{-3},
//				{},
//				{},
//				{},
//				{}
//		};
//
//		List<Integer> expectedOutput = Arrays.asList(
//				null,
//				null,
//				null,
//				null,
//				-3,
//				null,
//				0,
//				-2);

		/*
		 * Example 2:
		 *
		 * Verifies handling of duplicate minimum values.
		 */

		String[] operations = { "MinStack", "push", "push", "push", "push", "pop", "getMin", "pop", "getMin", "pop",
				"getMin" };

		Integer[][] arguments = { {}, { 512 }, { -1024 }, { -1024 }, { 512 }, {}, {}, {}, {}, {}, {} };

		List<Integer> expectedOutput = Arrays.asList(null, null, null, null, null, null, -1024, null, -1024, null, 512);

		List<Integer> output = new ArrayList<>();

		MinStack minStack = null;

		/*
		 * Simulate LeetCode operation execution.
		 */
		for (int i = 0; i < operations.length; ++i) {

			String operation = operations[i];

			switch (operation) {

			case "MinStack":

				minStack = new MinStack();

				output.add(null);

				break;

			case "push":

				minStack.push(arguments[i][0]);

				output.add(null);

				break;

			case "pop":

				minStack.pop();

				output.add(null);

				break;

			case "top":

				output.add(minStack.top());

				break;

			case "getMin":

				output.add(minStack.getMin());

				break;

			default:

				throw new IllegalArgumentException("Unsupported operation: " + operation);
			}
		}

		System.out.println("Output\t\t:\t" + output);

		System.out.println("Expected Output\t:\t" + expectedOutput);

		/*
		 * Validate output against expected results.
		 */
		boolean isMatching = output.size() == expectedOutput.size();

		int index = 0;

		while (isMatching && index < output.size()) {

			Integer out = output.get(index);

			Integer expectedOut = expectedOutput.get(index);

			if (out == null && expectedOut == null) {

				// Both null => Match.

			} else if ((out == null && expectedOut != null) || (out != null && expectedOut == null)
					|| !(out.equals(expectedOut))) {

				isMatching = false;

				break;
			}

			index++;
		}

		System.out.println("Matching\t:\t" + isMatching);
	}
}

/**
 * Min Stack implementation supporting O(1) minimum lookup.
 *
 * Uses:
 *
 * 1. elementStack 2. minStack
 *
 * minStack stores all active minimum values.
 */
class MinStack {

	/**
	 * Stores all stack elements.
	 */
	private Stack<Integer> elementStack;

	/**
	 * Stores minimum candidates.
	 */
	private Stack<Integer> minStack;

	/**
	 * Initializes the two stacks.
	 */
	public MinStack() {

		elementStack = new Stack<>();

		minStack = new Stack<>();
	}

	/**
	 * Pushes a value onto the stack.
	 *
	 * If the value is less than or equal to the current minimum, it is also pushed
	 * onto minStack.
	 *
	 * @param value Value to push
	 */
	public void push(int value) {

		elementStack.push(value);

		if (minStack.isEmpty() || minStack.peek() >= value) {

			minStack.push(value);
		}
	}

	/**
	 * Removes the top element.
	 *
	 * LeetCode guarantees pop() is never called on an empty stack.
	 */
	public void pop() {

		Integer value = elementStack.pop();

		if (value.equals(minStack.peek())) {

			minStack.pop();
		}
	}

	/**
	 * Returns the top element.
	 *
	 * LeetCode guarantees top() is never called on an empty stack.
	 *
	 * @return Top element
	 */
	public int top() {

		return elementStack.peek();
	}

	/**
	 * Returns the current minimum element.
	 *
	 * LeetCode guarantees getMin() is never called on an empty stack.
	 *
	 * @return Current minimum element
	 */
	public int getMin() {

		return minStack.peek();
	}

	@Override
	public String toString() {

		return "elementStack=" + elementStack + "\nminStack=" + minStack;
	}
}