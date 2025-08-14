package DAA;

import java.util.*;


public class FractinalK {

    public static double fraction_or_whole(double capacity, double[][] a){
        double remaining=capacity;
        double totalprofit=0;
        
        for(int i=0;i<a.length;i++ )
        {    double weights = a[i][0];
            double profit = a[i][1];
            if (weights == 0) {
                if (profit > 0) {
                    totalprofit += profit;
                }
                continue;
            }
            if(weights<=remaining){
                totalprofit+=profit;
                remaining-=weights; 
            }

            else {
                totalprofit+=(profit*(remaining/weights));
                break;
            }  
        }
        return totalprofit;

    }

    public static void main(String[] args) {
        double capacity=850;
         
        	
        double boxes[][]={{7,360}, {0,83}, {30,59}, {22,130}, {80,431}, {94,67}, {11,230}, {81,52}, {70,93}, {64,125},
                  {59,670}, {18,892}, {0,600}, {36,38}, {3,48}, {8,147}, {15,78}, {42,256}, {9,63}, {0,17}, {42,120},
                  {47,164}, {52,432}, {32,35}, {26,92}, {48,110}, {55,22}, {6,42}, {29,50}, {84,323}, {2,514}, {4,28}, {18,87}, 
                  {56,73}, {7,78}, {29,15}, {93,26}, {44,78}, {71,210}, {3,36}, {86,85}, {66,189}, {31,274}, {65,43}, {0,33}
                  ,{79,10}, {20,19}, {65,389}, {52,276}, {13,312}};
          //deceasing value or profit
          long start = System.nanoTime();
        Arrays.sort(boxes, (a, b) -> Double.compare(b[1], a[1]));
        double decreasing_profit=fraction_or_whole(capacity, boxes); 
        long decreasing_profit_time= System.nanoTime() - start;
        System.out.printf("In first method, [Decreasing values] : %.2f and time took: %d ns %n. ",decreasing_profit, decreasing_profit_time);

          
        //increasing weights
        start=System.nanoTime();
        Arrays.sort(boxes, (a, b) -> Double.compare(a[0], b[0]));
        double increasing_weights=fraction_or_whole(capacity, boxes);
        long increasing_weights_time=System.nanoTime()-start;
        System.out.printf("In second method, [Increasing weights] : %.2f and time took: %dns %n. ",increasing_weights,increasing_weights_time);

        //decrasing ratio
        start=System.nanoTime();
        Arrays.sort(boxes, (a, b) -> Double.compare(b[1]/b[0], a[1]/a[0]));
        double decreasing_pbyw=fraction_or_whole(capacity, boxes);
        long decreasing_pbyw_time=System.nanoTime()-start;
        System.out.printf("In third method, [Decreasing pi/wi] : %.2f and time took: %dns %n. ",decreasing_pbyw,decreasing_pbyw_time);

        double max1=Math.max(increasing_weights, decreasing_profit);
        double max2=Math.max(max1, decreasing_pbyw);

           if(max2==increasing_weights){
            System.out.println("Best is : Increasing weights method.");
           }
           else if(max2==decreasing_profit){
            System.out.println("Best is: Decreasing profits. ");
           }
           else {
            System.out.println("Best is: Decreasing ratio of pi/wi. ");
           }
            
    }
}
