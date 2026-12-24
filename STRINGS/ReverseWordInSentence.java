package STRINGS;

public class ReverseWordInSentence {
    public static void main(String[] args) {
       String str="I am an online educator";
       String ans="";
       java.lang.StringBuilder sb=new java.lang.StringBuilder("");
       for(int i=0; i<str.length(); i++){
        char ch=str.charAt(i);
        if(ch!=' '){
            sb.append(ch);
        }else{ // ch == ' '
           sb.reverse();
           ans=ans+sb;
           ans=ans+" ";
           sb=new java.lang.StringBuilder("");
           }
        }
        sb.reverse();
        ans=ans+sb;
        System.out.println(ans);
    }
}
