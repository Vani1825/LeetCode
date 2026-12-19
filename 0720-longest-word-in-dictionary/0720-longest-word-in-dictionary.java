class Solution {
    class Node{
        Node[]links=new Node[26];
        boolean flag=false;
    }
    Node root=new Node();
    void insert(String word){
        Node node=root;
        for(int i=0;i<word.length();i++){
            int index=word.charAt(i)-'a';
            if(node.links[index]==null){
                node.links[index]=new Node();
            }
            node=node.links[index];
        }
        node.flag=true;
    }
    public String longestWord(String[] words) {
        for(String word:words)insert(word);
        String ans="";
        for(String word:words){
            Node node=root;
            boolean valid=true;
            for(int i=0;i<word.length();i++){
                int index=word.charAt(i)-'a';
                if(node.links[index]==null)
                {
                    valid=false;
                    break;
                }
                node=node.links[index];
                if(!node.flag){
                    valid=false;
                    break;
                }
            }
            if(valid){
                    if(word.length()>ans.length() ||word.length()==ans.length() && word.compareTo(ans)<0){
                        ans=word;
                    }
            }
        }
        return ans;
    }
}