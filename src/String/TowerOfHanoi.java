package String;

public class TowerOfHanoi {
    public static void Hanoi(int n, char s , char h,char d){
        if(n==1){
            System.out.println("move"+n+"disc fromt"+s+"to"+d);
            return;
        }
        Hanoi(n-1,s,d,h);
        System.out.println("move"+n+"disc fromt"+s+"to"+d);
        Hanoi(n-1,h,s,d);
    }
    public static void main(String args []){
        Hanoi(5,'S','H','D');
    }
}
