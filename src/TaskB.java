import java.util.ArrayList;
import java.util.Scanner;
public class TaskB{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        ArrayList<String> list=new ArrayList<>();
        int count=0;

        for(int i=0;i<n;i++){
            String x=sc.next();
            list.add(x);
            if(x.charAt(0)=='A'){
                count++;
            }
        }
        System.out.print(count);
    }
}