
public class Largenumber_array_Day2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
	int[] n = {25,10,45,80,15};
	
	int max = n[0];
	for(int i=1;i<n.length;i++)
	{
		if(max<=n[i])
		{
		 max = n[i];
		}
		
		
	}
	
	System.out.println("Largest number is "+max);
	
		

	}

}
