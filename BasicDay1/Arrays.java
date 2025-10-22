package BasicDay1;

public class Arrays {

	public static void main(String[] args) {
		
		
		// int array types
				int[] MyArray = {1,2,3,4,5,6}; // Arrays can be assigned by different types 1st type 
				
				var MyArray1 = new int[]{1,2,3,4,5,6}; // Another way to assign array using var
				System.out.println(MyArray[0]);
				System.out.println(MyArray1[1]);
				
				int[] RestrictedArray = new int[5]; // Length of array is assigned by this type  
				RestrictedArray[0] = 10;
				RestrictedArray[1] = 20;
				RestrictedArray[2] = 30;
				RestrictedArray[3] = 40;
				RestrictedArray[4] = 50;
				
				System.out.println(RestrictedArray[4]);
				
				                       // 0 index       1st index 
				int[][] DoubleArray = {{1,2,3,4,5,6} ,{10,20,30,40,50}}; // 1st type to assign 2D array 
				
				System.out.println(DoubleArray[1][3]); // 1st index k 3rd element choose karenge tu 40 answer ayega
				
		                                         // 0 index       1st index
				var DoubleArray1 = new int[][] {{1,2,3,4,5,6} ,{10,20,30,40,50}}; // 2nd type to assign 2D array 
				
				                                    
				System.out.println(DoubleArray1[0][2]); // 0 index ka 2nd element choose krenge tu 3 answer ayega
				
				
				// String array types
				
				String[] Names = {"Syeda" , "Mariam" , "Khalid"}; // Same type goes for string arrays
				System.out.println(Names[1]);
				
				// String is non Primitive user can get alot of different methods
			    
				var Nameswithvar = new String[] {"Syeda" , "Mariam" , "Khalid"};
				System.out.println(Nameswithvar[0].toUpperCase());
			    
				System.out.println(Nameswithvar.length); // Length of array is 3 
			

	}

}
