public class Permutations {

    /**
     * Recursively prints all permutations of a string.
     *
     * @param letters the characters that still need to be used
     * @param s       the characters chosen so far
     */
    public static void generatePermutations(String letters, String s) {
        if (letters.length() == s.length()) {
            System.out.println(s);
        } else {
            for (int i = 0; i < letters.length(); i++) {
                String newLetters = letters; //letters.substring(0, i) + letters.substring(i+1);
                generatePermutations(newLetters, s + letters.substring(i, i + 1));
            }
        }
    }

    public static void main(String[] args) {
        System.out.println("Permutations of A");
        generatePermutations("A", "");
        System.out.println();

        System.out.println("Permutations of AB");
        generatePermutations("AB", "");
        System.out.println();

        System.out.println("Permutations of CAT");
        generatePermutations("CAT", "");
        System.out.println();

        System.out.println("Permutations of DOG");
        generatePermutations("DOG", "");
        System.out.println();

        System.out.println("Permutations of BIRD");
        generatePermutations("BIRD", "");

    }

}
