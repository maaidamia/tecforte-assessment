
public class ReverseString {
   public static void main(String[] args){
      String input = "abcd";
      System.out.println(reverseString(input));
   }

   public static String reverseString(String str){
      char[] arr = str.toCharArray();
      String reversed = "";
      for(int i = arr.length-1; i >=0; i--){
         reversed += arr[i];
      }
      return reversed;
}
}