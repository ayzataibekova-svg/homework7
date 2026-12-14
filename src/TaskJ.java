import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;
public class TaskJ{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        ArrayList<String> list=new ArrayList<>();
        for(int i=0;i<n;i++){
            String x=sc.next();
            if(x.length()>=4){
                list.add(x);
            }
        }
        Collections.sort(list);
        for(int i=0;i<list.size();i++){
            System.out.print(list.get(i)+" ");
        }
    }
}