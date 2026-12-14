import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;
public class TaskL{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        ArrayList<Integer> odd=new ArrayList<>();
        ArrayList<Integer> even=new ArrayList<>();
        for(int i=0;i<n;i++){
            int x=sc.nextInt();
            if(x%2==0){
                even.add(x);
            }else{
                odd.add(x);
            }
        }
        Collections.sort(odd);
        Collections.sort(even,Collections.reverseOrder());
        for(int i=0;i<odd.size();i++){
            System.out.print(odd.get(i)+" ");
        }
        for(int i=0;i<even.size();i++){
            System.out.print(even.get(i)+" ");
        }
    }
}