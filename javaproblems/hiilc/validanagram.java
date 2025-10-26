package hiilc;
class validanagram {
    public boolean isAnagram(String s1, String s2) {
           if(s1.length()!=s2.length()){
                    return false;
                }
                char freq[]=new char[128];
                for(char c:s1.toCharArray()){
                    freq[c]++;
                }
                for(char c:s2.toCharArray()){
                    freq[c]--;
                }
                for(int i:freq){
                    if(i!=0){
                        return false;
                    }
                }
                return true;
    }
}