public class CountD {
    // User defined method
    static int countDs(String sentence) {
        int count = 0;
        for(int i = 0; i < sentence.length(); i++) {
            if (sentence.charAt(i) == 'd' || sentence.charAt(i) == 'D')
                count++;
        }
        return count;
    }

    // Entry point of Java program
    public static void main(String[] args) {
        System.out.println(countDs("My friend Dylan got distracted in school."));
    }
}