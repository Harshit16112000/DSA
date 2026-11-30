class Solution {
    public boolean isPalindrome(String s) {
        s = s.toLowerCase();
        String str = "";
        for( char ch: s.toCharArray())
        {
            if(Character.isLetterOrDigit(ch))
               str += ch;
        }

        return checkPalindrome(str,0,str.length() -1);
    }

    boolean checkPalindrome(String str, int ini, int last)
    {
        if(ini >= last) return true;

        if(str.charAt(ini) != str.charAt(last)) return false;

        ini = ini + 1;
        last = last - 1;
        return checkPalindrome(str,ini, last);
    }
}