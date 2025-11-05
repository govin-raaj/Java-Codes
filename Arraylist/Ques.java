import java.util.*;

public class Ques {
    //Brute force
    public static int storeWater(ArrayList<Integer> height){
        int maxwater=0;
        for(int i=0;i<height.size();i++){
            for(int j=i+1;j<height.size();j++){
                int ht=Math.min(height.get(i),height.get(j));
                int wdt=j-i;
                int currwater=ht*wdt;
                maxwater=Math.max(maxwater, currwater);
            }
        }
        return maxwater;
    }

    //2pointer approach
    public static int storewater2(ArrayList<Integer> height){
        int maxwater=0;
        int lp=0;
        int rp= height.size()-1;
        while(lp<rp){
            int ht=Math.min(height.get(lp), height.get(rp));
            int wdt=rp-lp;
            int currwater=ht * wdt;
            maxwater=Math.max(maxwater,currwater);

            if(height.get(lp)<height.get(rp)){
                lp++;
            }else{
                rp--;
            }
        }
        return maxwater;
    }
    
    public static void main(String agrs[]){
        ArrayList<Integer> list= new ArrayList<>();
        list.add(1);
        list.add(8);
        list.add(6);
        list.add(2);
        list.add(5);
        list.add(4);
        list.add(8);
        list.add(3);
        list.add(7);
        
        System.out.println(storewater2(list));
    }
}
