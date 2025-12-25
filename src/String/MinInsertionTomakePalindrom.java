package String;

public class MinInsertionTomakePalindrom {
    public static int f(String s , int i , int j){
        if(i>j)return 0;
        if(i == j) return 1;

        if(s.charAt(i)==s.charAt(j))return 2 + f(s,i+1,j-1);
        return Math.max(f(s,i+1,j),f(s,i,j-1));
    }
    public static int MinInsertion(String str){
        return str.length()-f(str,0,str.length()-1);
    }
    public static void main(String args []){
        System.out.println(MinInsertion("codingninjas"));
    }
}
