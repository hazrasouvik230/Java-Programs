public class CountVowels {
    static int countVowels(String str) {
        int count = 0;
        String vowels = "AEIOU";
        for(int i = 0; i < str.length(); i++) {
            if(vowels.contains(String.valueOf(str.charAt(i)).toUpperCase())) {
                /*
                    This line breaks down as follows:
                        1. str.charAt(i) - Gets the character at index i from the string
                        2. String.valueOf(...) - Converts that single character into a String object (since charAt() returns a char, not a String)
                        3. .toUpperCase() - Converts the resulting string to uppercase
                    Combined effect: It takes a character from the string at position i, converts it to uppercase, and returns it as a String.
                */
                count++;
            }
        }
        return count;
    }
    public static void main(String[] args) {
        System.out.println(countVowels("Prediction"));
    }
}
