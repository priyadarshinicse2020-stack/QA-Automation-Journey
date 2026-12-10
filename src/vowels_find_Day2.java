
public class vowels_find_Day2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String s = "automatn";
		int i= 0;
		int count =0;
		for( i = 0;i< s.length();i++) {
		if(s.charAt(i) ==  'a' || s.charAt(i) == 'e' ||s.charAt(i) == 'i' ||s.charAt(i) == 'o' ||s.charAt(i) == 'u')
		{
			count++;
		}
		
		

	}
		System.out.println("Number vowels is : "+count);
}
}