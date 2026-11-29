
class Solution {
    static List<String> ans;

    public List<String> letterCombinations(String digits) {
        ans = new ArrayList<>();

        HashMap<Character, String> mapping = new HashMap<>();

        if (digits.length() == 0) {
            return ans;
        }

        mapping.put('2', "abc");
        mapping.put('3', "def");
        mapping.put('4', "ghi");
        mapping.put('5', "jkl");
        mapping.put('6', "mno");
        mapping.put('7', "pqrs");
        mapping.put('8', "tuv");
        mapping.put('9', "wxyz");

        String curr_str = "";

        helper(0, digits, mapping, curr_str);

        return ans;
    }

    void helper(int idx, String digit,
                Map<Character, String> mapping,
                String curr_str) {

        if (idx == digit.length()) {
            ans.add(curr_str);
            return;
        }

        char ch = digit.charAt(idx);

        for (char letter : mapping.get(ch).toCharArray()) {

            curr_str = curr_str + letter;

            helper(idx + 1, digit, mapping, curr_str);

            curr_str = curr_str.substring(0, curr_str.length() - 1);
        }
    }
}
