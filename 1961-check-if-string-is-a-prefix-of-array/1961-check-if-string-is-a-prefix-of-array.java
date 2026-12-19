
class Solution {
    public boolean isPrefixString(String s, String[] words) {

        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < words.length; i++) {

            // Add the current word
            sb.append(words[i]);

            // Check if it matches s
            if (sb.toString().equals(s)) {
                return true;
            }

            // If it becomes longer than s, no need to continue
            if (sb.length() > s.length()) {
                return false;
            }
        }

        return false;
    }
}
