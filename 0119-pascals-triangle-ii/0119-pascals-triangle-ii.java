class Solution {
    public List<Integer> getRow(int rowIndex) {
        List<Integer> res = new ArrayList<>();
        res.add(1);

        for(int i=0;i<rowIndex ;i++){
            List<Integer> row = new ArrayList<>();
            row.add(1);

            for(int j=0;j<res.size()-1;j++){
                row.add(res.get(j) + res.get(j+1));
            }

            row.add(1);
            res = row;
        }
        return res;
    }
}