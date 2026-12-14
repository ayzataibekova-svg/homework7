import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;
public class TaskK{
    public static void main(String[] args){
        Scanner in=new Scanner(System.in);
        ArrayList<Integer> list=new ArrayList<>();
        while(in.hasNextInt()){
            int x=in.nextInt();
            list.add(x);
        }
        Collections.sort(list);
        for(int i=0;i<list.size();i++){
            System.out.print(list.get(i)+" ");
        }
    }
}