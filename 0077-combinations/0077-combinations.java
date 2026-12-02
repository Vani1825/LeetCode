class Solution {
    public void generate(int start,int n,int k,List<Integer>ds, List<List<Integer>>res){
        if(ds.size()==k){
            res.add(new ArrayList<>(ds));
            return ;
        }
        for(int i=start;i<=n;i++){
            ds.add(i);
            generate(i+1,n,k,ds,res);
            ds.remove(ds.size()-1);
        }
    }
    public List<List<Integer>> combine(int n, int k) {
        List<List<Integer>>res=new ArrayList<>();
        List<Integer>ds=new ArrayList<>();
        generate(1,n,k,ds,res);
        return res;
    }
}