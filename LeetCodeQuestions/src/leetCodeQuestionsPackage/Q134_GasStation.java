package leetCodeQuestionsPackage;

/**
 * LeetCode Q134 - Gas Station
 * ----------------------------------------
 *
 * Overview:
 *   Find a starting station that can complete a circular route given gas and travel cost at each station.
 *
 * Example:
 *   gas=[1,2,3,4,5], cost=[3,4,5,1,2] -> 3 (expected problem answer).
 *
 * Approach:
 *   This implementation totals gas/cost, identifies a maximum local deficit, then scans backward to infer a start. Marked for revisit in existing code; not the conventional greedy proof.
 *
 * Complexity:
 *   Initial scan O(n). Current backward loop has no demonstrated termination bound; do not treat it as a proven O(n) solution without review.
 *
 */

public class Q134_GasStation {

	// To be revisited. 
	public static void main(String[] args) {
//		int[] gas = new int[] {1,2,3,4,5};
//		int[] cost = new int[] {3,4,5,1,2};
		
//		int[] gas = new int[] {5,1,2,3,4};
//		int[] cost = new int[] {4,4,1,5,1};
		
		int[] gas = new int[] {31,32,33,34,35,36,37,38,39,40,41,42,43,44,45,46,47,48,49,50,1,2,3,4,5,6,7,8,9,10,11,12,13,14,15,16,17,18,19,20,21,22,23,24,25,26,27,28,29,30};
		int[] cost = new int[] {36,37,38,39,40,41,42,43,44,45,46,47,48,49,50,1,2,3,4,5,6,7,8,9,10,11,12,13,14,15,16,17,18,19,20,21,22,23,24,25,26,27,28,29,30,31,32,33,34,35};
		
		int resp = canCompleteCircuit(gas, cost);
		System.out.println(resp);

	}
	
	public static int canCompleteCircuit(int[] gas, int[] cost) {
		int totalGas = 0;
        int totalCost = 0;
//        int[] inputRequired = new int[gas.length];
        int maxInputRequired = -1;
        int maxInputRequiredIndex = -1;

        for (int i=0; i<gas.length; ++i) {
            totalGas += gas[i];
            totalCost += cost[i];
            
            // To go from i to i+1; you need cost[i], out of which gas[i] will be already procured at i.
            // So you need to come with cost[i] - gas[i] atleast, to be able to go to the next station
            // This is the min input required to go from this node to next.
//            inputRequired[i] = cost[i] - gas[i];
            int initialInputRequired = cost[i] - gas[i];
            
            if (maxInputRequiredIndex == -1 || maxInputRequired <= initialInputRequired) {
            	maxInputRequired = initialInputRequired;
            	maxInputRequiredIndex = i;
            }            
        }

        if (totalGas < totalCost) {
            return -1;
        }
        
        // Now start back tracking from the location where maximum input is required, and work until the location of 0 input required.
        // Based on the max input required, we calculate how much input should each station have at min.
        // The station with 0 or lesser input required is where we can start
        
        int index = maxInputRequiredIndex;
        int newInputRequired = 0;
        
        while (index >= 0 && index < gas.length) {
        	newInputRequired = cost[index] + newInputRequired - gas[index];
        	
        	if (newInputRequired <= 0) {
        		break;
        	}
        	
        	if (index == 0) {
        		index = cost.length - 1;
        	} else {
        		index--;
        	}
        }
        
        return index;
		
	}

}
