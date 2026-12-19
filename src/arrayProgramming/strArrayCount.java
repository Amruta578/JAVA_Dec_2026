/*write a method which takes one parameter as String array, and print all the elements with its length.

input : {"Maulik", "Technocredits", "Hi"}
output : Maulik -> 6
		 Technocredits -> 13
		 Hi -> 2*/

package arrayProgramming;

public class strArrayCount {

	public static void charCount(String[] arr) {
		for(int i = 0; i<arr.length; i++){
			String word = arr[i];
			int length = word.length();
			System.out.println(word+"---->"+length);
		}
	}
	
	
	public static void main(String[] args) {
		String[] input =  {"Maulik", "Technocredits", "Hi"};
		charCount(input);

	}

}
