class Solution {
    public void reverseString(char[] s) {
        reverseUsingRecursion(s,0,s.length -1 );
    }

    void reverseUsingRecursion(char []s, int ini, int last)
    {
        if( ini >= last) return;

        char temp = s[ini];
        s[ini] = s[last];
        s[last] = temp;
        ini = ini+1;
        last = last-1;
        reverseUsingRecursion(s,ini,last);
    }
}