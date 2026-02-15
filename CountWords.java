public class CountWords {
    static int countWords(String str) {
        String[] words = str.split(" ");
        /*
            This line breaks down as follows:
                1. String[] - Declares a variable that will hold an array of strings
                2. words - The name of the array variable
                3. str.split(" ") - Splits the string str at every space character (" ") and returns an array of the resulting substrings
            Combined effect: It takes a sentence and splits it into individual words, storing them in an array.
        */
        return words.length;
    }

    public static void main(String[] args) {
        System.out.println(countWords("Just an example here move along"));
    }
}
