package arrayProgramming;
/*Assignment - 40 : 30th Jun'2024 [40 mins] find total number of digits in array. 
input : {"tec1hn3o","cr1e1d1i1t1s","india","pune1","A22nvit","tirth"}
output : 14*/

public class strArrDigitCount{

    public static void sumOfDigits(String[] arr) {
    	int sumOfDigits = 0;
    	for(int i = 0; i<arr.length; i++) {
    		String word = arr[i];
    		for(int j = 0; j<word.length(); j++ ) {
    			char ch = word.charAt(j);
    			if(Character.isDigit(ch)) {
    				sumOfDigits +=Character.getNumericValue(ch);
    			}
    		}
    	}
    	System.out.println(sumOfDigits);
    }
    
    public static void main(String[] args) {
    	String[] input = {"tec1hn3o","cr1e1d1i1t1s","india","pune1","A22nvit","tirth"};
    	sumOfDigits(input);
    }
}



