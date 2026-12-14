import java.util.ArrayList;
import java.util.Scanner;
public class TaskD{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        ArrayList<Double> list=new ArrayList<>();
        int count=0;
        double sum=0;

        for(int i=0;i<n;i++){
            double x=sc.nextDouble();
            list.add(x);

            if(x<0){
                count++;
                sum+=x;
            }
        }

        System.out.printf("%d %.2f",count,sum);
    }
}