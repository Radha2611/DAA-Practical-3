package apnajava.Greedy;

import java.util.ArrayList;

public class Activity {
    public static void main(String[] args) {
        int start[]={1, 3, 0 ,5 ,3, 5 ,6, 8, 8, 2, 12};
        int end[]={4 ,5 ,6 ,7, 9 ,9, 10 ,11, 12, 14, 16};
        int profit[]={10,15,14,12,20,30,32,28,30,40,45};
      
        ArrayList<Integer> ans=new ArrayList<>();

        //1st act
        int maxAct=1;
        ans.add(0);
        int lastend=end[0];
        int totalProfit = profit[0];

        for(int i=1;i<end.length;i++){
        if(start[i]>=lastend){
            maxAct++;
            ans.add(i);
            lastend=end[i];
            totalProfit+=profit[i];
            }
        }

        System.out.println("Maximum activities : "+maxAct);
        for(int i=0;i<ans.size();i++){
            System.out.println("A"+ans.get(i)+" ");
        }
        System.out.println("Profit earned: "+totalProfit);
    }
}

