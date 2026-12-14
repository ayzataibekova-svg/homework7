import java.util.ArrayList;
import java.util.Scanner;
public class TaskC{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        ArrayList<Integer> list=new ArrayList<>();
        int n1=sc.nextInt();
        ArrayList<Integer> list1=new ArrayList<>();
        for(int i=0;i<n;i++){
            int x=sc.nextInt();
            list.add(x);
        }
        for(int i=0;i<n1;i++){
            int x1=sc.nextInt();
            list1.add(x1);
        }
        list.addAll(list1);

        for(int i=0;i<list.size();i++){
            System.out.print(list.get(i)+" ");
        }
    }
}