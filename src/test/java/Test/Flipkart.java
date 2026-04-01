package Test;

public class Flipkart {

	public static void main(String[] args) {
		 String s="aaabbbccabef";
	 
	 for(int i=0;i<s.length();i++)
	 {
		 int count=1;
		 for(int j=i+1;j<s.length();j++)
		 {
			if(s.charAt(i)==s.charAt(j))
			{
				count++;
				i++;
			}
			else {
				break;	
			} 
		 }		 
		 System.out.print(count+""+s.charAt(i));
	 }	
}
}