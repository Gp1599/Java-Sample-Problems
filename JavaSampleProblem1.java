/**
 *  This is an example of how I implement a Java method that a client gives me.
 */
public class JavaSampleProblem1 {
    /**
     * This calculates the longest palindrome substring in the specified input string.
     * @param input the input string to be used to find its palindrom substring.
     * @return the longest substring palindrom of the input string. If it can't be found, the empty string is returned.
     */
    public static String longestPalindromSubstring(String input){
        //Base case: input is a null string or it's no longer than 1 character
        if(input == null || input.length() < 2){
            return "";
        }

        // Starting with the full length, it detects which substring is the longest palindrome substring
        for(int l = input.length(); l > 1; l--){
            for(int i = 0; i <= (input.length() - l); i++){
                //Initializing index variables
                int start = i;
                int end = i + l - 1;
                int left = start;
                int right = end;
                boolean palindrome = true;
                //Check to see if the current substring is the palindrome
                while (left <= right){
                    //If the left character and the right character do not match, the current substring is skipped
                    if(input.charAt(left) != input.charAt(right)){
                        palindrome = false;
                        break;
                    }
                    left++;
                    right--;
                }
                // Returns the current substring if its a palindrome
                if(palindrome){
                    return input.substring(start, end + 1);
                }
            }
        }
        // If no palindrome substring is found, then the empty string is returned
        return "";
    }
}