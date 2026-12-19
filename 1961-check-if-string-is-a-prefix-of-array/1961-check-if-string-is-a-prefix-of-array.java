    class Solution {
        public boolean isPrefixString(String s, String[] words) {
            int j=0,k=0,count=0;
            for(int i=0;i<s.length();i++){
                if(j==words[k].length()){
                    count=count+j;
                    k++;
                    j=0;
                }if(k==words.length)
                  return false;
        
                if(s.charAt(i)!=words[k].charAt(j++)){
                    return false;
                }
            }
          
            if(j==words[k].length())
            return true;
            return false;
        }
        
    }