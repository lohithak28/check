/**
 * Prim's MST using adjacency list + min-heap.
 * T: O(E log V)
 */
import java.util.*;
class PrimMST {
    static class Pair { int v,w; Pair(int v,int w){this.v=v;this.w=w;} }
    static int prim(int n, List<List<Pair>> g){
        boolean[] vis=new boolean[n];
        PriorityQueue<Pair> pq=new PriorityQueue<>((a,b)->a.w-b.w);
        pq.add(new Pair(0,0));
        int cost=0, used=0;
        while(!pq.isEmpty() && used<n){
            Pair cur=pq.poll();
            if (vis[cur.v]) continue;
            vis[cur.v]=true; cost+=cur.w; used++;
            for(Pair nei: g.get(cur.v)){
                if(!vis[nei.v]) pq.add(new Pair(nei.v, nei.w));
            }
        }
        return cost;
    }
    public static void main(String[] args){
        int n=4;
        List<List<Pair>> g=new ArrayList<>();
        for(int i=0;i<n;i++) g.add(new ArrayList<>());
        // undirected graph
        BiConsumer<Integer,Integer> addEdge = (u)->{}; // placeholder
        // edges
        int[][] edges={{0,1,10},{0,2,6},{0,3,5},{1,3,15},{2,3,4}};
        for(int[] e: edges){
            g.get(e[0]).add(new Pair(e[1], e[2]));
            g.get(e[1]).add(new Pair(e[0], e[2]));
        }
        System.out.println(prim(n,g)); // 19
    }
}
