package leetCodeQuestionsPackage;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.Stack;

/**
 *
 * LeetCode Q150 - Evaluate Reverse Polish Notation
 *
 * 📘 Problem Statement:
 *
 * Evaluate the value of an arithmetic expression written in Reverse Polish
 * Notation (RPN).
 *
 * Valid operators:
 *
 * +, -, *, /
 *
 * Each operand may be an integer or another expression.
 *
 * Division truncates toward zero.
 *
 * 🧩 Example 1:
 *
 * Input:
 *
 * ["2", "1", "+", "3", "*"]
 *
 * Expression:
 *
 * ((2 + 1) * 3)
 *
 * Evaluation:
 *
 * 2 1 + 3 *
 *
 * Push 2 Push 1 Apply + => 3
 *
 * Push 3 Apply * => 9
 *
 * Output:
 *
 * 9
 *
 * 🧩 Example 2:
 *
 * Input:
 *
 * ["4", "13", "5", "/", "+"]
 *
 * Expression:
 *
 * 4 + (13 / 5)
 *
 * Evaluation:
 *
 * Push 4 Push 13 Push 5
 *
 * Apply / => 13 / 5 = 2
 *
 * Push 2
 *
 * Apply + => 4 + 2 = 6
 *
 * Output:
 *
 * 6
 *
 * ⚙️ Approach:
 *
 * Use a stack of operands.
 *
 * For every token:
 *
 * If token is a number: Push onto stack.
 *
 * If token is an operator: Pop top two operands. Evaluate expression. Push
 * result back.
 *
 * At the end:
 *
 * The stack contains exactly one element, which is the final answer.
 *
 * 🧩 Dry Run:
 *
 * Tokens:
 *
 * ["2", "1", "+", "3", "*"]
 *
 * Stack:
 *
 * []
 *
 * Push 2
 *
 * [2]
 *
 * Push 1
 *
 * [2, 1]
 *
 * +
 *
 * Pop 1 Pop 2
 *
 * 2 + 1 = 3
 *
 * Push 3
 *
 * [3]
 *
 * Push 3
 *
 * [3, 3]
 *
 * *
 *
 * Pop 3 Pop 3
 *
 * 3 * 3 = 9
 *
 * Push 9
 *
 * [9]
 *
 * Answer = 9
 *
 * 🧮 Complexity Analysis:
 *
 * Time : O(N)
 *
 * Every token is processed exactly once.
 *
 * Space : O(N)
 *
 * In the worst case, all operands may be present in the stack simultaneously.
 *
 * 🧠 Key Insights:
 *
 * - Reverse Polish Notation removes the need for parentheses. - Operator
 * precedence becomes irrelevant. - Stack naturally stores intermediate results.
 * - Operand order matters for subtraction and division.
 *
 * Important:
 *
 * operand1 = second pop operand2 = first pop
 *
 * Therefore:
 *
 * operand1 - operand2
 *
 * NOT:
 *
 * operand2 - operand1
 *
 * 🔍 Related Topics:
 *
 * Stack, Expression Evaluation, Postfix Expressions, Reverse Polish Notation
 *
 * Author: Nishant Anand Repository: LeetCode
 
 * Overview:
 *   Evaluate tokens of a postfix arithmetic expression using integer operations.
 *
 * Example:
 *   tokens=["2","1","+","3","*"] -> 9.
 *
 * Complexity:
 *   O(n) time and O(n) stack space.
 *
 */
public class Q150_EvaluateReversePolishNotation {

	/**
	 * Supported arithmetic operators.
	 */
	private static final Set<String> OPERATORS = new HashSet<>(List.of("+", "-", "*", "/"));

	/**
	 * Demonstrates Reverse Polish Notation evaluation.
	 *
	 * @param args Command-line arguments
	 */
	public static void main(String[] args) {

		String[] tokens = { "2", "1", "+", "3", "*" };

		int result = evalRPN(tokens);

		System.out.println(result);
	}

	/**
	 * Evaluates a Reverse Polish Notation expression.
	 *
	 * Algorithm:
	 *
	 * Number -> Push
	 *
	 * Operator -> Pop 2 operands -> Evaluate -> Push result
	 *
	 * @param tokens RPN expression tokens
	 *
	 * @return Evaluated result
	 */
	public static int evalRPN(String[] tokens) {

		Stack<Integer> operands = new Stack<>();

		for (String token : tokens) {

			/*
			 * Operator encountered.
			 *
			 * Evaluate the top two operands.
			 */
			if (OPERATORS.contains(token)) {

				/*
				 * Invalid expression.
				 *
				 * An operator requires two operands.
				 */
				if (operands.size() < 2) {
					return Integer.MIN_VALUE;
				}

				/*
				 * Operand order is important.
				 *
				 * Example:
				 *
				 * Stack: [10, 2]
				 *
				 * /
				 *
				 * 10 / 2
				 *
				 * NOT:
				 *
				 * 2 / 10
				 */
				int operand2 = operands.pop();

				int operand1 = operands.pop();

				int result = evaluate(operand1, operand2, token);

				operands.push(result);

			} else {

				/*
				 * Numeric token.
				 */
				operands.push(Integer.parseInt(token));
			}
		}

		return operands.pop();
	}

	/**
	 * Evaluates a binary arithmetic operation.
	 *
	 * @param operand1 First operand
	 * @param operand2 Second operand
	 * @param token    Operator
	 *
	 * @return Computed result
	 */
	private static int evaluate(int operand1, int operand2, String token) {

		if (token.equals("+")) {

			return operand1 + operand2;

		} else if (token.equals("-")) {

			return operand1 - operand2;

		} else if (token.equals("*")) {

			return operand1 * operand2;

		} else {

			return operand1 / operand2;
		}
	}
}