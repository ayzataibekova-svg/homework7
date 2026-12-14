import java.util.ArrayList;
import java.util.Scanner;
public class TaskH{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        ArrayList<Integer> list=new ArrayList<>();
        for(int i=0;i<n;i++){
            int x=sc.nextInt();
            list.add(x);
        }
        int min=list.get(0);
        for(int i=0;i<list.size();i++){
            if(list.get(i)<min){
                min=list.get(i);
            }
        }
        for(int i=0;i<list.size();i++){
            System.out.print((list.get(i)-min)+" ");
        }
    }
}