package Day16;
import java.util.*;

public class MergeTwoSortedArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		int[] a = {1,4,6};
		int[] b = {2,3,4};
		List<Integer> res = new ArrayList<>();
		int i =0;
		int j = 0;
		
		
		while(i<a.length && j<b.length) {
			
			if(a[i] < b[j]) {
				res.add(a[i]);
				i++;
			}
			else {
				res.add(b[j]);
				j++;
			}
			
		}
		
		while(i<a.length) {
			res.add(a[i]);
			i++;
		}
		while(j<b.length) {
			res.add(b[j]);
			j++;
		}
		
		for(int p=0; p<res.size(); p++) {
			System.out.println(res.get(p));
		}
//		
//		System.out.println(res
//				);

	}

}
