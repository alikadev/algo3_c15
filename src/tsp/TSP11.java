package tsp;
//======================================================================
public class TSP11 implements TSP {
    public void salesman(TSPPoint[] t, int[] path) {
        int i, j;
        int n = t.length;
        boolean[] visited = new boolean[n];
        int thisPt, closestPt = 0;
        double shortestDist;

        thisPt = n-1;
        if (thisPt < 0) return;
        visited[thisPt] = true;
        path[0] = n-1;  // chose the starting city
        for(i=1; i<n; i++) {
            shortestDist = Double.MAX_VALUE;
            for(j=0; j<n; j++) {
                if (visited[j])
                    continue;
                double dx = t[thisPt].x - t[j].x;
                double dy = t[thisPt].y - t[j].y;
                double distance = Math.sqrt(dx*dx + dy*dy);
                if (distance < shortestDist ) {
                    shortestDist = distance;
                    closestPt = j;
                }
            }
            path[i] = closestPt;
            visited[closestPt] = true;
            thisPt = closestPt;
        }
    }
}
