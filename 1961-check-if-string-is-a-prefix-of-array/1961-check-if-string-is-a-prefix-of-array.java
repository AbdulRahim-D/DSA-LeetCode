    class Solution {
        public boolean isPrefixString(String s, String[] words) {
            int j=0,k=0;
            for(int i=0;i<s.length();i++){
                if(j==words[k].length()){
                    k++;
                    j=0;
                } 
                if(k==words.length) return false;// when there is no elements in words array but in s string 

                if(s.charAt(i)!=words[k].charAt(j++)) return false;
        
            }
          
            if(j==words[k].length()) return true;// checking if the words is completely traversed 
        
            return false;
        }
        
    }