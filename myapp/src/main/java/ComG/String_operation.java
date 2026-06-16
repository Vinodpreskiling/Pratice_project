package ComG;

public class String_operation {

	public static void main(String[] args) {

String s = "Vinod Kumar";
        String rev = "";
        for (int i = s.length() - 1; i >= 0; i--) {
            rev += s.charAt(i);
        }
        System.out.println(rev);
        if(s.equals(rev)) {
        	System.out.println("palindrome:");
        }
        else {
         	System.out.println("Not palindrome:");
        }
        System.out.println(s.toUpperCase());
        System.out.println(s.toLowerCase());
        String s2="vinod";
        String s3=s+" "+s2; 
        System.out.println(s3);
        System.out.println(s.replace(" ", ""));

        

	}

}
