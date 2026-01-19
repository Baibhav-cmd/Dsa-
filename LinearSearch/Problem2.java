package LinearSearch;

public class Problem2 {
    public static void main(String[] args) {
        String str = "HelloWorld";
        char target = 'a';
        boolean result = searchInString(str, target);
        if (result) {
            System.out.println("Character found: " + target);
        } else {
            System.out.println("Character not found: " + target);
        }

    }

    static boolean searchInString(String str, char target) {
        if (str.length() == 0) {
            return false;
        }
        for (int i = 0; i < str.length(); i++) {
            if (str.charAt (i) == target) {
                return true;
            }
        }
        return false;
    }

}
