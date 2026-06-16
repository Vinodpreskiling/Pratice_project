package ComG;
public class String2oper {
public static void main(String[] args) {
String s = "Java";
int v = 0, c = 0;
        for (int i = 0; i < s.length(); i++) {
            System.out.println(s.charAt(i));
            if(s.charAt(i)=='a'|| s.charAt(i)=='i' || s.charAt(i)=='e'||s.charAt(i)=='o' ||s.charAt(i)=='u'){
            	v++;
            }
            else {
            	c++;
            }
        }

System.out.println("Vowels: " + v);
        System.out.println("Consonants: " + c);

String s2 = "Java is easy";
        String[] words = s2.split(" ");
        System.out.println(words.length);

for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            int count = 0;
            for (int j = 0; j < s.length(); j++) {
                if (s.charAt(j) == ch)
                    count++;
            }
            System.out.println(ch + " : " + count);


        }
String result = "";
for (char ch : s.toCharArray()) {
            if (!result.contains(String.valueOf(ch)))
                result += ch;
        }
        System.out.println(result);


	}

}
