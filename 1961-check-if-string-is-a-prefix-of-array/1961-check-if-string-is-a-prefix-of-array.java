class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int n = s.length();
        StringBuilder sb = new StringBuilder();
        for(String a:words){
            sb.append(a);
            if(n == sb.length() && s.equals(sb.toString()) ){
                return true;  
            }
        }
        return false;
    }
}