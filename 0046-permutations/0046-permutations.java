class Solution {

    public static void generate(List<Integer> ds, boolean freq[],int nums[],int n,List<List<Integer>>res){
        if(ds.size()==n){
            res.add(new ArrayList<>(ds));
            return ;
        }
        for(int i=0;i<n;i++){
            if(!freq[i]){
                freq[i]=true;
                ds.add(nums[i]);
            
            generate(ds,freq,nums,n,res);
            ds.remove(ds.size()-1);
            freq[i]=false;
            }
        }
    }
    public List<List<Integer>> permute(int[] nums) {
        int n=nums.length;
        List<Integer> ds=new ArrayList<>();
        List<List<Integer>>res=new ArrayList<>();
        boolean freq[]=new boolean [n];
        generate(ds,freq,nums,n,res);
        return res;
    }
}