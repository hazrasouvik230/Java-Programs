public class CountWords {
    static int countWords(String str) {
        String[] words = str.split(" ");
        return words.length;
    }

    public static void main(String[] args) {
        System.out.println(countWords("Just an example here move along"));
    }
}
