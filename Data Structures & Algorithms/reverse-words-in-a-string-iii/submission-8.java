class Solution {
    public String reverseWords(String s) {
        StringBuilder a = new StringBuilder();
        String[] tokens = s.split(" ");
        for(int j =0 ; j < tokens.length;j++){
            for(int i = tokens[j].length() - 1 ; i >= 0; i--){
            a.append(tokens[j].charAt(i));
          }
            a.append(" ");
        }
         
        return a.toString().trim();
    }
}
