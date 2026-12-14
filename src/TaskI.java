import java.util.ArrayList;
import java.util.Scanner;
public class TaskI{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        ArrayList<Integer> list=new ArrayList<>();
        int x=sc.nextInt();
        while(x!=0){
            if(x>0){
                list.add(x);
            }
            x=sc.nextInt();
        }
        for(int i=list.size()-1;i>=0;i--){
            System.out.print(list.get(i)+" ");
        }
    }
}