import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;
public class TaskM{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        ArrayList<Integer> list=new ArrayList<>();
        ArrayList<Integer> result=new ArrayList<>();
        for(int i=0;i<n;i++){
            int x=sc.nextInt();
            list.add(x);
            result.add(0);
        }
        Collections.sort(list);
        int left=0;
        int right=n-1;
        for(int i=0;i<n;i++){
            if(i%2==0){
                result.set(left,list.get(i));
                left++;
            }else{
                result.set(right,list.get(i));
                right--;
            }
        }
        for(int i=0;i<result.size();i++){
            System.out.print(result.get(i)+" ");
        }
    }
}