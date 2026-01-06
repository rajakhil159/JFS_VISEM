import java.util.Scanner;

class Prasprog{
public static void main(String args[]){
    String bin_s="111110001";
    int ans= Integer.parseInt(bin_s,2);
    System.out.println("bin_string:" + bin_s + "\tDecimal :" +ans);

    String Oct_s="12";
    ans= Integer.parseInt(Oct_s,8);
    System.out.println("Oct_s:" + Oct_s + "\tDecimal :" +ans);
    
    String hex_s="12A";
    ans= Integer.parseInt(hex_s,16);
    System.out.println("hex_s_s:" + hex_s + "\tDecimal :" +ans);
    
    String dec_s="12";
    ans= Integer.parseInt(dec_s,10);
    System.out.println("dec_s:" + dec_s + "\tDecimal :" +ans);
    
    System.out.println("Enter a binary string :");
    Scanner sc =new Scanner(System.in);
    bin_s=sc.next();
    int dec_ans= Integer.parseInt(bin_s,2);
    System.out.println("The Answer is :"+dec_ans);
    sc.close();

    
}
}