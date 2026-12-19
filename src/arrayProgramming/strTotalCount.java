/*Write a method which takes one parameter as String array, and returns the sum of length of all the elements.

input : {"Maulik", "Technocredits", "Hi"}
output : 21*/

package arrayProgramming;

public class strTotalCount {

	public int totalCharCount(String[] arr) {
		int totalChar = 0;
		for(int i=0; i<arr.length; i++) {
			String word = arr[i];
			totalChar += word.length();
		}
	//	System.out.println(totalChar);
		return totalChar;
	}
	
	public static void main(String[] args) {
		String[] input = {"Maulik", "Technocredits", "Hi"};
		
		strTotalCount str = new strTotalCount();
		//str.totalCharCount(input);
		
		//or
		
		int output = str.totalCharCount(input);
		System.out.println(output);
		
	}
}
