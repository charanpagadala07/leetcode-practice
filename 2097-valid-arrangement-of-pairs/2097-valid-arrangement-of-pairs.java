class Solution {
    public int[][] validArrangement(int[][] pairs) {
        Map<Integer, Deque<Integer>> graph = new HashMap<>();
        Map<Integer, Integer> degree = new HashMap<>();

        for(int[] pair:pairs){
            int u = pair[0];
            int v = pair[1];

            graph.computeIfAbsent(u, k-> new ArrayDeque<>()).add(v);

            degree.put(u, degree.getOrDefault(u,0)+1);
            degree.put(v, degree.getOrDefault(v,0)-1);

        }

        int start = pairs[0][0];

        for(int node:degree.keySet()){
            if(degree.get(node)==1){
                start = node;
                break;
            }
        }

        List<int[]> result = new ArrayList<>();

        dfs(start, graph, result);

        Collections.reverse(result);

        return result.toArray(new int[result.size()][]);
    }

    public void dfs(int node, Map<Integer, Deque<Integer>> graph, List<int[]> result){
        Deque<Integer> edges = graph.get(node);

        while(edges != null && !edges.isEmpty()){
            int next = edges.poll();
            dfs(next, graph, result);
            result.add(new int[]{node, next});
        }
    }
}