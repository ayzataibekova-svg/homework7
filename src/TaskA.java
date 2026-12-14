import java.util.ArrayList;
import java.util.Scanner;
public class TaskA{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        ArrayList<Integer> list=new ArrayList<>();

        for(int i=0;i<n;i++){
            int x=sc.nextInt();
            if(x<0){
                x=0;
            }
            list.add(x);
        }
        for(int i=0;i<list.size();i++){
            System.out.print(list.get(i)+" ");
        }
    }
}