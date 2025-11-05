import java.util.*;


public class Bfs {
    static class Edge{
        int src;
        int des;
        int wt;
        public Edge(int s,int d,int w){
            this.src=s;
            this.des=d;
            this.wt=w;
        }
    }

    static void createGraph(ArrayList<Edge>[] graph){
        /*
            0-------1-----3
            |            / \
            |           /_ _5-----6
            2----------4
        */

        for(int i=0;i<graph.length;i++){
            graph[i]=new ArrayList<>();
        }

        graph[0].add(new Edge(0, 1, 1));
        graph[0].add(new Edge(0, 2, 1));

        graph[1].add(new Edge(1, 0, 1));
        graph[1].add(new Edge(1, 3, 1));

        graph[2].add(new Edge(2, 0, 1));
        graph[2].add(new Edge(2, 4, 1));

        graph[3].add(new Edge(3, 1, 1));
        graph[3].add(new Edge(3, 4, 1));
        graph[3].add(new Edge(3, 5, 1));

        graph[4].add(new Edge(4, 2, 1));
        graph[4].add(new Edge(4, 3, 1));
        graph[4].add(new Edge(4, 5, 1));

        graph[5].add(new Edge(5, 3, 1));
        graph[5].add(new Edge(5, 4, 1));
        graph[5].add(new Edge(5, 6, 1));

        graph[6].add(new Edge(6, 5, 1));
    }
    


    public static void bfs(ArrayList<Edge>[] graph){
        boolean vis[]=new boolean[graph.length];
        for (int i =0;i<graph.length;i++){
            if(!vis[i]){
                bfsUtil(graph,vis);
            }
        }
    }
    public static void bfsUtil(ArrayList<Edge>[] graph,boolean vis[]){//O(V+E)
        Queue<Integer> q=new LinkedList<>();
        
        q.add(0);//source

        while (!q.isEmpty()) {
            int curr=q.remove();

            if(!vis[curr]){
                System.out.print(curr+" ");
                vis[curr]=true;
                for(int i=0;i<graph[curr].size();i++){
                    Edge e=graph[curr].get(i);
                    q.add(e.des);
                }
            }
        }
    }


    public static void dfs(ArrayList<Edge>[] graph){
        boolean vis[]=new boolean[graph.length];
        for(int i=0;i<graph.length;i++){
            if(!vis[i]){
                dfsUtil(graph, i, vis);}
        }
    }
    public static void dfsUtil(ArrayList<Edge>[] graph, int curr, boolean vis[]){//O(v+e)
        //visited curr
        System.out.print(curr+" ");
        vis[curr]=true;
        
        for(int i=0;i<graph[curr].size();i++){
            Edge e=graph[curr].get(i);
            if(!vis[e.des]){
                dfsUtil(graph, e.des, vis);
            }
        }
    
    }



    public static boolean detectCycle(ArrayList<Edge>[] graph){
        boolean vis[]=new boolean[graph.length];
        for(int i=0;i<graph.length;i++){
            if(!vis[i]){
                if(detectCycleUtil(graph,vis,i,-1)){
                    return true;
                }
            }
        }
        return false;
    }
    public static boolean detectCycleUtil(ArrayList<Edge>[] graph,boolean vis[],int curr,int par){
        vis[curr]=true;
        for(int i=0;i<graph[curr].size();i++){
            Edge e=graph[curr].get(i);
            //case3
            if(!vis[e.des]){
                if(detectCycleUtil(graph, vis, e.des, curr)){
                    return true;
                }
            }
            //case1
            else if(vis[e.des] && e.des!=par){
                return true;
            }
            //case2 do nothing continue;
        }
        return false;
    }

    public static boolean iscylcle(ArrayList<Edge>[] graph){
        boolean vis[]=new boolean[graph.length];
        boolean stack[]=new boolean[graph.length];
        for(int i=0;i<graph.length;i++){
            if(!vis[i]){
                if(iscylcleUtil(graph,i,vis,stack)){
                    return true;
                }
            }
        }
        return false;
    }
    public static boolean iscylcleUtil(ArrayList<Edge>[] graph,int curr,boolean vis[],boolean stack[]){
        vis[curr]=true;
        stack[curr]=true;

        for(int i=0;i<graph[curr].size();i++){
            Edge e=graph[curr].get(i);
            if(stack[e.des]){//cycle exists
                return true;
            }
            else if(!vis[e.des]&& iscylcleUtil(graph, e.des, vis, stack)){
                return true;
            }
        }
        stack[curr]=false;
        return false;
    }


    public static boolean isBipartite(ArrayList<Edge>[] graph){//O(V+E)
        int col[]=new int[graph.length];

        for(int i=0;i<col.length;i++){
            col[i]=-1;//no color
        }

        Queue<Integer> q=new LinkedList<>();

        for(int i=0; i<graph.length; i++){
            if(col[i]==-1){//bfs
                q.add(i);
                col[i]=0;//yellow
                while(!q.isEmpty()){
                    int curr=q.remove();
                    for(int j=0; j<graph[curr].size(); j++){
                        Edge e=graph[curr].get(j);//e.des
                        if(col[e.des]==-1){
                            int nxtCol= col[curr]==0 ? 1 : 0;
                            col[e.des]=nxtCol;
                            q.add(e.des);
                        }else if (col[e.des]==col[curr]) {
                            return false;//NOt bipartite
                        }
                    }
                }
            }
        }
        return true;
    }


    public static void main(String[] args) {
        
        int v=7;
        @SuppressWarnings("unchecked")
        ArrayList<Edge>[] graph=new ArrayList[v];
        createGraph(graph);
        // bfs(graph);
        // System.out.println();
        dfs(graph);
        // System.out.println(detectCycle(graph));
        //System.out.println(iscylcle(graph));

    }    
}
