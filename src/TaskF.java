import java.util.ArrayList;
import java.util.Scanner;
public class TaskF{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        ArrayList<Integer> list=new ArrayList<>();

        for(int i=0;i<n;i++){
            int x=sc.nextInt();
            list.add(x);
        }
        for(int i=list.size()-1;i>=0;i--){
            System.out.print(list.get(i)+" ");
        }
    }
}