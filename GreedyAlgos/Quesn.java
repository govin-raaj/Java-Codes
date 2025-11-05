import java.util.*;;
public class Quesn{
    //Activity selection problem
    // public static void main(String[] args) {
    //     int start[]={1,3,0,5,8,5};
    //     int end[]={2,4,6,7,9,9};

    //     //If end array is not sorted
    //     // int activities[][]=new int[start.length][3];
    //     // for(int i=0;i<start.length;i++){
    //     //     activities[i][0]=i;
    //     //     activities[i][1]=start[i];
    //     //     activities[i][2]=end[i];
    //     // }
    //     // //lamda fnc
    //     // Arrays.sort(activities,Comparator.comparingDouble(o->o[2]));

    //     int maxAct=0;
    //     ArrayList<Integer> ans=new ArrayList<>();
    //     maxAct=1;
    //     ans.add(0);//.add(activities[0][0])
    //     int lastEnd=end[0];//activities[0][2]
    //     for(int i=1;i<end.length;i++){
    //         if(start[i]>=lastEnd){
    //             maxAct++;
    //             ans.add(i);//activities[i][0]
    //             lastEnd=end[i];//activities[i][2]
    //         }
    //     }
    //     System.out.println("max activities = "+maxAct );
    //     for(int i=0;i<ans.size();i++){
    //         System.out.print("A"+ans.get(i)+" ");;
    //     }
    //     System.out.println();
    // }





    //fractional Knapsack problem
    // public static void main(String[] args) {
    //     int val[]={60,100,120};
    //     int weight[]={10,20,30};
    //     int W=50;

    //     double ratio[][]=new double[val.length][2];//0th clm->indx , 1st clm->ratio

    //     for(int i=0;i<val.length;i++){
    //         ratio[i][0]=i;
    //         ratio[i][1]=val[i]/(double)weight[i];
    //     }
    //     Arrays.sort(ratio,Comparator.comparingDouble(o->o[1]));//ascending order

    //     int capacity=W;
    //     int finalValue=0;
    //     for(int i=ratio.length-1;i>=0;i--){
    //         int idx=(int)ratio[i][0];
    //         if(capacity>=weight[idx]){//fully included
    //             finalValue+=val[idx];
    //             capacity-=weight[idx];
    //         }else{//fractionaly included
    //             finalValue+=(ratio[i][1]*capacity);
    //             capacity=0;
    //             break;
    //         }
    //     }
    //     System.out.println("final value= "+finalValue);
    // }




    //Minimun sum absolute difference pairs
    // public static void main(String[] args) {//O(nlogn)
    //  int A[]={1,2,3};
    //  int B[]={2,1,3};
    //  Arrays.sort(A);
    //  Arrays.sort(B);
    //  int mindif=0;
    //  for(int i=0;i<A.length;i++){
    //     mindif+=Math.abs(A[i]-B[i]);
    //  }   
    //  System.out.println("Minimum sum of absolute difference pairs is "+mindif);
    // }




    //Maximum length chain of pairs
    // public static void main(String[] args) {//O(nlogn)
    //     int pairs[][]={{5,24},{39,60},{5,28},{27,40},{50,90}};
    //     Arrays.sort(pairs,Comparator.comparingDouble(o->o[1]));
    //     int chainlen=1;
    //     int pairEnd=pairs[0][1];
    //     for(int i=1;i<pairs.length;i++){
    //         if(pairs[i][0]>pairEnd){
    //             chainlen++;
    //             pairEnd=pairs[i][1];
    //         }
    //     }
    //     System.out.println("Maximum chain length is "+chainlen);
    // }



    //Indian coin system
    // public static void main(String[] args) {
    //     Integer coins[]={1,2,5,10,20,50,100,500,2000};
    //     Arrays.sort(coins,Comparator.reverseOrder());
    //     int countOFCoins=0;
    //     int amount=601;
    //     ArrayList<Integer>ans=new ArrayList<>();
    //     for(int i=0;i<coins.length;i++){
    //         if(coins[i]<=amount){
    //             while (coins[i]<=amount) {
    //                 countOFCoins++;
    //                 ans.add(coins[i]);
    //                 amount-=coins[i];
    //             }
    //         }
    //    }
    //    System.out.println("min no of coins used "+countOFCoins);
    //    for(int i=0;i<ans.size();i++){
    //     System.out.print(ans.get(i)+" ");
    //    }
    // }





    //job sequencing problem
    static class Job{
        int profit;
        int deadline;
        int id;
        public Job(int i,int p,int d){
            id=i;
            profit=p;
            deadline=d;
        }
    }
    public static void main(String[] args) {
        int jobsinfo[][]={{4,20},{1,10},{1,30},{1,20}};
        ArrayList<Job> jobs=new ArrayList<>();

        for(int i=0;i<jobsinfo.length;i++){
            jobs.add(new Job(i, jobsinfo[i][1], jobsinfo[i][0]));
        }

        Collections.sort(jobs,(obj1,obj2)->obj2.profit-obj1.profit);//descending order of profit

        ArrayList<Integer>seq =new ArrayList<>();
        int time=0;
        for(int i=0;i<jobs.size();i++){
            Job curr=jobs.get(i);
            if(curr.deadline>time){
                seq.add(curr.id);
                time++;
            }
        }
        //print seq
        System.out.println("max jobs = "+seq.size());
        for(int i=0;i<seq.size();i++){
            System.out.print(seq.get(i)+" ");
        }
        System.out.println();
    }

}