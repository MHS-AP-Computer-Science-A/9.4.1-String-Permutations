public class Permutations {

    /**
     * Recursively prints all permutations of a string.
     *
     * @param letters the characters that still need to be used
     * @param s       the characters chosen so far
     */
    public static void generatePermutations(String letters, String s) {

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
