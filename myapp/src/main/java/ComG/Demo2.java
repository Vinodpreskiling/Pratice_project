package ComG;
class Demo2 {
    public static void main(String[] args) {
 
        String job = "Vinod kumar and vinod ";
 
        System.out.println(job);
        System.out.println(job.toUpperCase());  
        System.out.println(job.toLowerCase());   
        System.out.println(job.charAt(0));       
        System.out.println(job.length());
        System.out.println(job.trim().length()); // remove white spaces
        System.out.println(job.endsWith("d"));//FALSE
        System.out.println(job.startsWith("V"));//true
        System.out.println(job.isBlank());//false
        System.out.println(job.isEmpty());//false
        System.out.println(job.replace("v", "k"));
 
        String words[] = job.split(" ");
 
        System.out.println("-----------");
        for (String word : words) {
            System.out.println(word);
        }
 
        // String is immutable (cannot change original value)
        job.concat(" Also a Developer");
        System.out.println(job);
 
        job = job.concat(" Also a Developer");
        System.out.println(job);
 
        // StringBuffer (mutable)
        StringBuffer sb = new StringBuffer("vinod kumar and vinod");
 
        sb.append(" Also a Developer");
        System.out.println(sb);
 
        sb.insert(0, "Mr. ");
        System.out.println(sb);
 
        sb.reverse();
        System.out.println(sb);
 
        sb.reverse();
        System.out.println(sb);
        
        System.out.println(sb.delete(23,27));
    }
}
