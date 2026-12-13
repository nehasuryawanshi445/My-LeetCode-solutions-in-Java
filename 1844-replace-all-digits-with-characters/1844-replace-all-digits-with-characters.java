class Solution {
    public String replaceDigits(String s) {
       char[] arr = s.toCharArray();

        for(int i = 0; i < arr.length; i++) {

            if(i % 2 != 0) {
                int temp = arr[i] - '0';
                char ch = arr[i - 1];
                ch += temp;
                arr[i] = ch;
            }
        }

        return new String(arr);
    }
}