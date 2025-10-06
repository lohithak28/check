/**
 * Kruskal's MST using Disjoint Set Union (Union-Find).
 * T: O(E log E)
 */
import java.util.*;
class KruskalMST {
    static class Edge {
        int u,v,w;
        Edge(int u,int v,int w){this.u=u;this.v=v;this.w=w;}
    }
    static class DSU {
        int[] p, r;
        DSU(int n){ p=new int[n]; r=new int[n]; for(int i=0;i<n;i++) p[i]=i; }
        int find(int x){ return p[x]==x? x : (p[x]=find(p[x])); }
        boolean union(int a,int b){
            a=find(a); b=find(b);
            if (a==b) return false;
            if (r[a]<r[b]) {int t=a;a=b;b=t;}
            p[b]=a; if (r[a]==r[b]) r[a]++;
            return true;
        }
    }
    static int mst(int n, List<Edge> edges){
        Collections.sort(edges, (e1,e2)->Integer.compare(e1.w,e2.w));
        DSU d=new DSU(n);
        int cost=0, used=0;
        for(Edge e: edges){
            if (d.union(e.u,e.v)){ cost+=e.w; used++; if (used==n-1) break; }
        }
        return cost;
    }
    public static void main(String[] args){
        int n=4;
        List<Edge> edges=new ArrayList<>();
        edges.add(new Edge(0,1,10));
        edges.add(new Edge(0,2,6));
        edges.add(new Edge(0,3,5));
        edges.add(new Edge(1,3,15));
        edges.add(new Edge(2,3,4));
        System.out.println(mst(n,edges)); // 19
    }
}
