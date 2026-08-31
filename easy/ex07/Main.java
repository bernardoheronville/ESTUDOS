class Solution {
    public boolean isPalindrome(int x) {
        String num = Integer.toString(x);
        int tam = num.length();
        for(int i = 0, j = tam - 1; i < tam / 2; i++, j--) {
            if(num.charAt(i) != num.charAt(j)) {
                i = tam;
                return false;
            }
        }
        return true;
    }
}