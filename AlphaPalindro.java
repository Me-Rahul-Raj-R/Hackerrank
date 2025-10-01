import java.io.*;
// import java.math.*;
// import java.security.*;
// import java.text.*;
// import java.util.*;
// import java.util.concurrent.*;
// import java.util.function.*;
// import java.util.regex.*;
// import java.util.stream.*;
// import static java.util.stream.Collectors.joining;
// import static java.util.stream.Collectors.toList;


class Result {

    /*
     * Complete the 'isAlphabeticPalindrome' function below.
     *
     * The function is expected to return a BOOLEAN.
     * The function accepts STRING code as parameter.
     */

    public static boolean isAlphabeticPalindrome(String code) {
    // Write your code here

    /*
     * Complete the 'isAlphabeticPalindrome' function below.
     *
     * The function is expected to return a BOOLEAN.
     * The function accepts STRING code as parameter.
     */

    // FIX 1: Renamed the method and changed the return type from 'int' to 'boolean'.
        // 1. Setup our two "fingers" or pointers.
        int left = 0;
        int right = code.length() - 1;

        // 2. Keep checking as long as the left finger is to the left of the right finger.
        while (left < right) {
            
            // 3. Move the left finger forward until it finds a letter.
            while (left < right && !Character.isLetter(code.charAt(left))) {
                left++;
            }
            
            // 4. Move the right finger backward until it finds a letter.
            while (left < right && !Character.isLetter(code.charAt(right))) {
                right--;
            }
            
            // 5. Compare the two letters (ignoring if they are capital or small).
            if (Character.toLowerCase(code.charAt(left)) != Character.toLowerCase(code.charAt(right))) {
                // FIX 2: If they don't match, return 'false' instead of 0.
                return false; 
            }
            
            // 6. If they matched, move both fingers closer to the middle.
            left++;
            right--;
        }
        
        // FIX 3: If the loop finished, it is a palindrome, so return 'true' instead of 1.
        return true;
    }
}

public class  AlphaPalindro{
    public static void main(String[] args) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(System.in));

        String code = bufferedReader.readLine();

        boolean result = Result.isAlphabeticPalindrome(code);

        System.out.println(result ? 1 : 0);

        bufferedReader.close();
    }
}