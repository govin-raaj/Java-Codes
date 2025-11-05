import java.util.*;

public class Classroom {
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
        
        for(int i=0;i<graph.length;i++){
            graph[i]=new ArrayList<>();
        }
        /*5-----> 0 <------ 4
          |                 |
          |                 |
         \ /               \ /
          2-----> 3 ------> 1        
         */
        // graph[2].add(new Edge(2, 3, 1));

        // graph[3].add(new Edge(3, 1, 1));

        // graph[4].add(new Edge(4, 0, 1));
        // graph[4].add(new Edge(4, 1, 1));
        
        // graph[5].add(new Edge(5, 0, 1));
        // graph[5].add(new Edge(5, 2, 1));


        //dijkistra wale graph notes mein +ve weight
        // graph[0].add(new Edge(0, 1, 2));
        // graph[0].add(new Edge(0, 2, 4));

        // graph[1].add(new Edge(1, 3, 7));
        // graph[1].add(new Edge(1, 2, 1));

        // graph[2].add(new Edge(2, 4, 3));

        // graph[3].add(new Edge(3, 5, 1));

        // graph[4].add(new Edge(4, 3, 2));
        // graph[4].add(new Edge(4, 5, 5));


        //bellmanford wale graph in notes -ve weight
        graph[0].add(new Edge(0, 1, 2));
        graph[0].add(new Edge(0, 2, 4));

        graph[1].add(new Edge(1, 2, -4));

        graph[2].add(new Edge(2, 3, 2));

        graph[3].add(new Edge(3, 4, 4));

        graph[4].add(new Edge(4, 1, -1));

    }

    //prims mst
    static class Pair2 implements Comparable<Pair2>{
        int v;
        int cost;
        public Pair2(int v,int cost){
            this.v=v;
            this.cost=cost;
        }
        @Override
        public int compareTo(Pair2 p2){
            return this.cost-p2.cost; //ascending order
        }
    }
    public static void primsMst(ArrayList<Edge>[] graph){
        boolean vis[]=new boolean[graph.length];
        PriorityQueue<Pair2> pq=new PriorityQueue<>();
        pq.add(new Pair2(0, 0));
        int fcost=0;

        while (!pq.isEmpty()) {
            Pair2 curr=pq.remove();
            if(!vis[curr.v]){
                vis[curr.v]=true;
                fcost+=curr.cost;
                for(int i=0;i<graph[curr.v].size();i++){
                    Edge e=graph[curr.v].get(i);
                    pq.add(new Pair2(e.des, e.wt));
                }
            }
        }
        System.out.println("Final min cost of mst is "+fcost);
    }


    //dijkistra
    static class Pair implements Comparable<Pair>{
        int n;
        int path;
        public Pair(int n,int path){
            this.n=n;
            this.path=path;
        }
        @Override
        public int compareTo(Pair p2){
            return this.path-p2.path;
        }
    }
    public static void dijkistra(ArrayList<Edge>[] graph,int src){
        int dist[]=new int[graph.length];
        for(int i=0;i<dist.length;i++){
            if(i!=src){
                dist[i]=Integer.MAX_VALUE;
            }
        }
        boolean vis[]=new boolean[graph.length];
        PriorityQueue<Pair> pq =new PriorityQueue<>();
        pq.add(new Pair(src, 0));

        while (!pq.isEmpty()) {
            Pair curr=pq.remove();
            if(!vis[curr.n]){
                vis[curr.n]=true;

                for(int i=0;i<graph[curr.n].size();i++){
                    Edge e= graph[curr.n].get(i);
                    int u=e.src;
                    int v=e.des;
                    int wt=e.wt;

                    if(dist[u]+wt < dist[v]){
                        dist[v]=dist[u]+wt;
                        pq.add(new Pair(v, dist[v]));
                    }
                }
            }
        }
        for(int i=0;i<dist.length;i++){
            System.err.print(dist[i]+" ");
        }
        System.out.println();
        
    }       


    //bellman ford
    public static void bellmanford(ArrayList<Edge>[] graph,int src){
        int dist[]=new int[graph.length];
        for(int i=0;i<dist.length;i++){
            if(i!=src){
                dist[i]=Integer.MAX_VALUE;
            }
        }

        for(int i=0;i<graph.length-1;i++){
            //O(E)
            for(int j=0;j<graph.length;j++){
                for(int k=0;k<graph[j].size();k++){
                    Edge e=graph[j].get(k);

                    if(dist[e.src]+e.wt < dist[e.des] && dist[e.src]!=Integer.MAX_VALUE){
                        dist[e.des]=dist[e.src]+e.wt;
                    }
                }
            }
        }
        for(int i=0;i<dist.length;i++){
            System.err.print(dist[i]+" ");
        }
        System.out.println();
    }



    //topological sort
    public static void topsort(ArrayList<Edge>[] graph){
        boolean vis[]=new boolean[graph.length];
        Stack<Integer> s = new Stack<>();
        
        for(int i=0;i<graph.length;i++){
            if(!vis[i]){
                topsortUtil(graph,i,vis,s);
            }
        }
        while (!s.isEmpty()) {
            System.out.print(s.pop()+" ");
        }
    }
    public static void topsortUtil(ArrayList<Edge>[] graph,int curr,boolean vis[],Stack<Integer> s){
        vis[curr]=true;
        for(int i=0;i<graph[curr].size();i++){
            Edge e=graph[curr].get(i);
            if(!vis[e.des]){
                topsortUtil(graph, e.des, vis, s);
            }
        }
        s.push(curr);
    }

    
    public static void calcInd(ArrayList<Edge>[] graph, int indeg[]){
        for(int i=0;i<graph.length;i++){
            int v=i;
            for(int j=0;j<graph[v].size();j++){
                Edge e=graph[v].get(j);
                indeg[e.des]++;
            }
        }
    }
    public static void topsortbfs(ArrayList<Edge>[] graph){
        int indeg[]=new int[graph.length];
        calcInd(graph, indeg);
        Queue<Integer> q=new LinkedList<>();
        for(int i=0;i<indeg.length;i++){
            if(indeg[i]==0){
                q.add(i);
            }
        }
        //bfs
        while (!q.isEmpty()) {
            int curr=q.remove();
            System.out.print(curr+" ");

            for(int i=0;i<graph[curr].size();i++){
                Edge e=graph[curr].get(i);
                indeg[e.des]--;
                if(indeg[e.des]==0){
                    q.add(e.des);
                }
            }
        }
        System.out.println();
    }



    //path finding
    public static void findpath(ArrayList<Edge>[] graph,int src,int dest, String path){
        if(src==dest){
            System.out.print(path+dest);
            return;
        }
        for(int i=0;i<graph[src].size();i++){
            Edge e=graph[src].get(i);
            findpath(graph, e.des, dest, path+src);
        }
    }

    public static void main(String[] args) {

        /*     (5)
           0---------1
                    / \
                (1)/   \(3)
                  /     \
                 2-------3
                /  (1)
            (2)/
              /
             4
         */
        int v=6;
        @SuppressWarnings("unchecked")
        ArrayList<Edge>[] graph= new ArrayList[v];
        createGraph(graph);
        dijkistra(graph, 0);
        bellmanford(graph, 0);
        primsMst(graph);
        //topsort(graph);
        // topsortbfs(graph);
        // System.out.println();
        // findpath(graph, 5, 1,"");
        // for(int i=0;i<v;i++){
        //     graph[i]=new ArrayList<>();
        // }
        // //vetex 0
        // graph[0].add(new Edge(0,1,5));

        // //vertex 1
        // graph[1].add(new Edge(1, 0, 5));
        // graph[1].add(new Edge(1, 2, 1));
        // graph[1].add(new Edge(1, 3, 3));

        // //vertex 2
        // graph[2].add(new Edge(2,1,1));
        // graph[2].add(new Edge(2,3,1));
        // graph[2].add(new Edge(2,4,2));

        // //vertex 3
        // graph[3].add(new Edge(3,2,1));
        // graph[3].add(new Edge(3,1,3));

        // //vertex 4
        // graph[4].add(new Edge(4,2,2));

        // //1s neighbour
        // for(int i=0;i<graph[1].size();i++){
        //     Edge e=graph[1].get(i);
        //     System.out.println(e.des);
        // }

    }
}
