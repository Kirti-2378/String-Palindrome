public class Stirng {
    public static void main(String[] args) {
        String s = "naman";
        String rev = "";

        for(int i = s.length() - 1; i >= 0; i--){
            rev += s.charAt(i);
        }

        if(s.equals(rev))
            System.out.print("Palindrome");
        else
            System.out.println("Not Plaindorme");
    }
}
