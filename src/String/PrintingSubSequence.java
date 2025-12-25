package String;

public class PrintingSubSequence {
    public static void printSubSeq(String str,String ans){
        if(str.isEmpty()){
            System.out.println(ans);
            return;
        }

        printSubSeq(str.substring(1),ans+str.charAt(0));
        printSubSeq(str.substring(1),ans);
    }
    public static void main(String args []){
        printSubSeq("ABC","");
    }
}
