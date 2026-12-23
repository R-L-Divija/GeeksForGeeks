class Solution {
    public ArrayList<ArrayList<Integer>> mergeOverlap(int[][] arr) {

        Arrays.sort(arr, (a,b) -> a[0] - b[0]);

        ArrayList<ArrayList<Integer>> res = new ArrayList<>();

        if(arr.length == 0) return res;

        int p0 = arr[0][0];
        int p1 = arr[0][1];

        for(int i = 1; i < arr.length; i++) {

            int x = arr[i][0];
            int y = arr[i][1];

            if(p1 >= x) {
                p1 = Math.max(p1, y);
            }
            else {
                ArrayList<Integer> p = new ArrayList<>();

                p.add(p0);
                p.add(p1);

                res.add(p);

                p0 = x;
                p1 = y;
            }
        }

        ArrayList<Integer> p = new ArrayList<>();
        p.add(p0);
        p.add(p1);

        res.add(p);

        return res;
    }
}