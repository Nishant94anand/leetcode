package leetCodeQuestionsPackage;

public class Q238_ProductOfArrayExceptSelf {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] nums = new int[] {1, 0, 3, 4, 5, 6};
		int[] prods = productExceptSelf(nums);
		
		System.out.println("\n===== Products =====\n");
		for (int prod : prods) {
			System.out.print(prod + " ");
		}

	}
	
	private static int[] productExceptSelf(int[] nums) {
        int len = nums.length;
        int[] pref = new int[len];
        pref[0] = 1;
        for (int i=1; i<len; ++i) {
            pref[i] = pref[i-1] * nums[i-1];
        }

        int[] suff = new int[len];
        suff[len - 1] = 1;
        for (int i=len-2; i>=0; --i) {
            suff[i] = suff[i+1] * nums[i+1];
        }

        int[] resp = new int[len];

        for (int i=0; i<len; ++i) {
            resp[i] = pref[i] * suff[i];
        }

        return resp;
        
    }

}
