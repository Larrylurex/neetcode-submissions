class Solution {
    private Map<Integer, Boolean> memo;
    public boolean wordBreak(String s, List<String> wordDict) {
        memo = new HashMap<>();
        memo.put(s.length(), true);
        return helper(0, s, wordDict);
    }

    private boolean helper(int begin, String s, List<String>wordDict) {
        if(memo.containsKey(begin)) return memo.get(begin);

        for(String word: wordDict) {
            if(begin + word.length() <= s.length() &&  
                 word.equals(s.substring(begin, begin + word.length()))) {
                if(helper(begin + word.length(), s, wordDict)) {
                    memo.put(begin, true);
                    return true;
                }
            }
        }
        memo.put(begin, false);
        return false;
    }
}
