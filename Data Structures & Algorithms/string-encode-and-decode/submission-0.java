class Solution {

     public String encode(List<String> strs) {
       StringBuilder sb = new StringBuilder();
       for (String s : strs){
           int i=0;
           while (i<s.length()){
               if (s.charAt(i)==';'){
                   sb.append("/;");
               } else if (s.charAt(i)=='/') {
                   sb.append("//");
               }else{
                   sb.append(s.charAt(i));
               }

               i++;
           }
           sb.append(";");
       }
       return sb.toString();
    }// /; // ;

    public List<String> decode(String str) {
          List<String> list = new ArrayList<>();
          StringBuilder sb = new StringBuilder();
          int i=0;
          while (i<str.length()){
              if (str.charAt(i)=='/'){
                  sb.append(str.charAt(i+1));
                  i+=2;
              } else if (str.charAt(i)!=';') {
                  sb.append(str.charAt(i));
                  i++;
              }else {
                  list.add(sb.toString());
                  sb.setLength(0);
                  i++;
              }
          }
          return list;
    }
}
