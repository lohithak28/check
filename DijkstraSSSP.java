/**
 * Dijkstra's Single Source Shortest Path for non-negative weights.
 * T: O(E log V) with priority queue.
 */
import java.util.*;
class DijkstraSSSP {
    static class Edge { int v,w; Edge(int v,int w){this.v=v;this.w=w;} }
    static int[] dijkstra(int n, List<List<Edge>> g, int src){
        int[] dist=new int[n]; Arrays.fill(dist, Integer.MAX_VALUE);
        dist[src]=0;
        PriorityQueue<int[]> pq=new PriorityQueue<>((a,b)->Integer.compare(a[1],b[1]));
        pq.add(new int[]{src,0});
        boolean[] vis=new boolean[n];
        while(!pq.isEmpty()){
            int[] cur=pq.poll();
            int u=cur[0];
            if(vis[u]) continue; vis[u]=true;
            for(Edge e: g.get(u)){
                if(dist[u]!=Integer.MAX_VALUE && dist[u]+e.w < dist[e.v]){
                    dist[e.v]=dist[u]+e.w;
                    pq.add(new int[]{e.v, dist[e.v]});
                }
            }
        }
        return dist;
    }
    public static void main(String[] args){
        int n=5;
        List<List<Edge>> g=new ArrayList<>();
        for(int i=0;i<n;i++) g.add(new ArrayList<>());
        // directed graph
        g.get(0).add(new Edge(1,10));
        g.get(0).add(new Edge(4,5));
        g.get(1).add(new Edge(2,1));
        g.get(1).add(new Edge(4,2));
        g.get(2).add(new Edge(3,4));
        g.get(3).add(new Edge(0,7));
        g.get(3).add(new Edge(2,6));
        g.get(4).add(new Edge(1,3));
        g.get(4).add(new Edge(2,9));
        g.get(4).add(new Edge(3,2));
        int[] dist = dijkstra(n,g,0);
        System.out.println(java.util.Arrays.toString(dist)); // [0, 8, 9, 7, 5]
    }
}
