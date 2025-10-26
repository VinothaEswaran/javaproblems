package hiilc;

class validpalindrome {
    public static String clean(String s){
        StringBuilder sb=new StringBuilder();
        for(char c:s.toCharArray()){
        if(Character.isLetterOrDigit(c)){
            sb.append(Character.toLowerCase(c));
        }
        }
        return sb.toString();
    }
    public static String reverse(String s){
       char c[]=s.toCharArray();
       int start=0;
       int end=c.length-1;
       while(start < end){
        char temp=c[start];
        c[start]=c[end];
        c[end]=temp;
        start++;
        end--;
       }
       return new String(c);
    }
    public boolean isPalindrome(String s) {
        String clean=clean(s);
        String str=reverse(clean);
        return clean.equals(str);
    }
}