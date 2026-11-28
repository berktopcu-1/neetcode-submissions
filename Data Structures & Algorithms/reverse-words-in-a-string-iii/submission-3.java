class Solution {
    public String reverseWords(String s) {
        String a = "";
        String[] tokens = s.split(" ");
        for(int j =0 ; j < tokens.length;j++){
            for(int i = tokens[j].length() - 1 ; i >= 0; i--){
            a += tokens[j].charAt(i);
          }
          a += " ";
        }
        a = a.trim();
        return a;
    }
}
