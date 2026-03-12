package Day16;



public class ClockRotation {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int[] arr = {1,2,3,4,5};
		
		int p = -4;
		
		
		p = p%arr.length;
		if(p<0) {
			p = p+arr.length;
		}
		
		for(int j=0; j< p; j++) {
			int k =arr[0];
			for(int i=0; i<arr.length - 1; i++) {
				arr[i] = arr[i+1];
			}
			arr[arr.length - 1] = k;
			
			
			
//			for(int i: arr) {
//				System.out.print(i+" ");
//			}
				

	}
		for(int i=0; i< arr.length; i++) {
			System.out.print(arr[i] + " ");
		}
	}

}
