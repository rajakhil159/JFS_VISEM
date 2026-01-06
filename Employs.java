import java.util.ArrayList;
import java.util.Scanner;

class Employs{
    public static void main(String args []){
        Scanner sc = new Scanner(System.in);
        int n=sc.nextInt();
        int sal = 0;
        int totalsal = 0;
        ArrayList<Integer> list = new ArrayList<>();
        for(int i=0;i<n;i++){
            sal= sc.nextInt();
            list.add(sal);
            totalsal += sal;

        }
        System.out.println(list);
        float avg = totalsal/ (float)n;
        System.out.println("Average is : "+avg);


    }
}