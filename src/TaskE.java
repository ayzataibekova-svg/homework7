import java.util.ArrayList;
import java.util.Scanner;
public class TaskE{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        ArrayList<Integer> list=new ArrayList<>();
        for(int i=0;i<n;i++){
            int x=sc.nextInt();
            list.add(x);
        }
        int last=list.get(list.size()-1);
        for(int i=list.size()-1;i>0;i--){
            list.set(i,list.get(i-1));
        }
        list.set(0,last);
        for(int i=0;i<list.size();i++){
            System.out.print(list.get(i)+" ");
        }
    }
}