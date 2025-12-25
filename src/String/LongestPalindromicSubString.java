package String;

public class LongestPalindromicSubString {
    public static int Better(String str){
        int low=-1;
        int high = -1;
        int maxLen = 0;
        for(int i = 1;i<str.length();i++){
            low=i;
            high=i;
            while(str.charAt(low)==str.charAt(high)){
                low--;high++;

                if(low<0 || high>=str.length()){
                    break;
                }
            }
            if (maxLen < high - low + 1) {
                maxLen = high - low + 1;
            }

            low=i-1;
            high=i;
            while(str.charAt(low)==str.charAt(high)){
                low--;high++;

                if(low<0 || high>=str.length()){
                    break;
                }
            }
            if (maxLen < high - low + 1) {
                maxLen = high - low + 1;
            }
        }
        return maxLen;
    }
    public static void main(String args []){
        System.out.println(Better("ABCCBADA")); // prints length only
    }
}
